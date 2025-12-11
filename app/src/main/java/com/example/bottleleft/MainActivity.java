package com.example.bottleleft;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextBottleSize, editTextDrank;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textBottleLeftResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextBottleSize = findViewById(R.id.editTextBottleSize);
        editTextDrank = findViewById(R.id.editTextDrank);
        btnCalc = findViewById(R.id.btnCalculateBottleLeft);
        btnCopy = findViewById(R.id.btnCopyBottleLeft);
        btnShare = findViewById(R.id.btnShareBottleLeft);
        btnReset = findViewById(R.id.btnResetBottleLeft);
        resultCard = findViewById(R.id.resultCardBottleLeft);
        textBottleLeftResult = findViewById(R.id.textBottleLeftResult);

        resultCard.setVisibility(View.VISIBLE);
        textBottleLeftResult.setText("Remaining water will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBottleLeft();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateBottleLeft() {
        String sizeStr = editTextBottleSize.getText().toString().trim();
        String drankStr = editTextDrank.getText().toString().trim();

        if (sizeStr.isEmpty() || drankStr.isEmpty()) {
            Toast.makeText(this, "Enter both bottle size and amount drank.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double size = Double.parseDouble(sizeStr);
            double drank = Double.parseDouble(drankStr);

            if (size <= 0 || drank < 0 || drank > size) {
                Toast.makeText(this, "Bottle size must be positive, drank must be 0–size.", Toast.LENGTH_SHORT).show();
                return;
            }

            double left = size - drank;
            resultText = "Remaining water: " + format.format(left) + " ml";
            textBottleLeftResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("BottleLeft Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextBottleSize.setText("");
        editTextDrank.setText("");
        resultText = "";
        textBottleLeftResult.setText("Remaining water will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}