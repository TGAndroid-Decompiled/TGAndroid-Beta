package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qo2 extends FrameLayout {
    public final TextView a;
    public final no2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final to2 f;

    public qo2(to2 to2Var, Context context) {
        super(context);
        this.f = to2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        addView(textView, b1f.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        no2 no2Var = new no2(to2Var, context);
        this.b = no2Var;
        addView(no2Var, b1f.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(jwb.b0(am.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(jh6.M0(2131751313, null), 6);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(am.o());
        editTextBoldCursor.addTextChangedListener(new a00(this));
        editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 2));
        editTextBoldCursor.setOnEditorActionListener(new fi((byte) 2));
        addView(editTextBoldCursor, b1f.e(72, 36, 85));
    }

    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    textView.setText(jh6.M0(2131747325, null).toUpperCase());
                }
            } else {
                textView.setText(jh6.M0(2131747324, null).toUpperCase());
            }
        } else {
            textView.setText(jh6.M0(2131747322, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        no2 no2Var = this.b;
        no2Var.d = vo2.o(no2Var.e.l1, 255);
        no2Var.a();
        no2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        to2 to2Var = this.f;
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    editTextBoldCursor.setText(String.valueOf(Color.blue(to2Var.l1)));
                }
            } else {
                editTextBoldCursor.setText(String.valueOf(Color.green(to2Var.l1)));
            }
        } else {
            editTextBoldCursor.setText(String.valueOf(Color.red(to2Var.l1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(52.0f), 1073741824));
    }
}
