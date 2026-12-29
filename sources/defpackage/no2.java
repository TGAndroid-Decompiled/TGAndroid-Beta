package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class no2 extends FrameLayout {
    public final TextView a;
    public final ko2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final qo2 f;

    public no2(qo2 qo2Var, Context context) {
        super(context);
        this.f = qo2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        addView(textView, euh.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        ko2 ko2Var = new ko2(qo2Var, context);
        this.b = ko2Var;
        addView(ko2Var, euh.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(yle.Z(nm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(fj6.M0(2131751277, null), 6);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(nm.o());
        editTextBoldCursor.addTextChangedListener(new q00(this));
        editTextBoldCursor.setOnFocusChangeListener(new lu0(this, (byte) 2));
        editTextBoldCursor.setOnEditorActionListener(new xi((byte) 2));
        addView(editTextBoldCursor, euh.e(72, 36, 85));
    }

    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    textView.setText(fj6.M0(2131747199, null).toUpperCase());
                }
            } else {
                textView.setText(fj6.M0(2131747198, null).toUpperCase());
            }
        } else {
            textView.setText(fj6.M0(2131747196, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        ko2 ko2Var = this.b;
        ko2Var.d = so2.p(ko2Var.e.o1, 255);
        ko2Var.a();
        ko2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        qo2 qo2Var = this.f;
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    editTextBoldCursor.setText(String.valueOf(Color.blue(qo2Var.o1)));
                }
            } else {
                editTextBoldCursor.setText(String.valueOf(Color.green(qo2Var.o1)));
            }
        } else {
            editTextBoldCursor.setText(String.valueOf(Color.red(qo2Var.o1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(52.0f), 1073741824));
    }
}
