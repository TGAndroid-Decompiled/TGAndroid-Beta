package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class lo2 extends FrameLayout {
    public final TextView a;
    public final io2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final oo2 f;

    public lo2(oo2 oo2Var, Context context) {
        super(context);
        this.f = oo2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        addView(textView, n0f.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        io2 io2Var = new io2(oo2Var, context);
        this.b = io2Var;
        addView(io2Var, n0f.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(svb.b0(ul.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(fg6.M0(2131751312, null), 6);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(ul.o());
        editTextBoldCursor.addTextChangedListener(new vz(this));
        editTextBoldCursor.setOnFocusChangeListener(new xt0(this, (byte) 2));
        editTextBoldCursor.setOnEditorActionListener(new ai((byte) 2));
        addView(editTextBoldCursor, n0f.e(72, 36, 85));
    }

    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    textView.setText(fg6.M0(2131747342, null).toUpperCase());
                }
            } else {
                textView.setText(fg6.M0(2131747341, null).toUpperCase());
            }
        } else {
            textView.setText(fg6.M0(2131747339, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        io2 io2Var = this.b;
        io2Var.d = qo2.o(io2Var.e.l1, 255);
        io2Var.a();
        io2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        oo2 oo2Var = this.f;
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    editTextBoldCursor.setText(String.valueOf(Color.blue(oo2Var.l1)));
                }
            } else {
                editTextBoldCursor.setText(String.valueOf(Color.green(oo2Var.l1)));
            }
        } else {
            editTextBoldCursor.setText(String.valueOf(Color.red(oo2Var.l1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(52.0f), 1073741824));
    }
}
