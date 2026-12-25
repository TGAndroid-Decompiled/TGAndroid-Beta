package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hr2 extends FrameLayout {
    public final TextView a;
    public final er2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final kr2 f;

    public hr2(kr2 kr2Var, Context context) {
        super(context);
        this.f = kr2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        addView(textView, eff.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        er2 er2Var = new er2(kr2Var, context);
        this.b = er2Var;
        addView(er2Var, eff.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(d7c.Z(cn.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(uo6.M0(2131751277, null), 6);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(cn.o());
        editTextBoldCursor.addTextChangedListener(new h10(this));
        editTextBoldCursor.setOnFocusChangeListener(new pv0(this, (byte) 2));
        editTextBoldCursor.setOnEditorActionListener(new hj((byte) 2));
        addView(editTextBoldCursor, eff.e(72, 36, 85));
    }

    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    textView.setText(uo6.M0(2131747232, null).toUpperCase());
                }
            } else {
                textView.setText(uo6.M0(2131747231, null).toUpperCase());
            }
        } else {
            textView.setText(uo6.M0(2131747229, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        er2 er2Var = this.b;
        er2Var.d = mr2.p(er2Var.e.o1, 255);
        er2Var.a();
        er2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        kr2 kr2Var = this.f;
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    editTextBoldCursor.setText(String.valueOf(Color.blue(kr2Var.o1)));
                }
            } else {
                editTextBoldCursor.setText(String.valueOf(Color.green(kr2Var.o1)));
            }
        } else {
            editTextBoldCursor.setText(String.valueOf(Color.red(kr2Var.o1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(52.0f), 1073741824));
    }
}
