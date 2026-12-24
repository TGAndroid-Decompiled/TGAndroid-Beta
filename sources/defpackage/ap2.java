package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ap2 extends FrameLayout {
    public final TextView a;
    public final xo2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final dp2 f;

    public ap2(dp2 dp2Var, Context context) {
        super(context);
        this.f = dp2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        addView(textView, n6f.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        xo2 xo2Var = new xo2(dp2Var, context);
        this.b = xo2Var;
        addView(xo2Var, n6f.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(p0c.Z(bm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(wi6.M0(2131751310, null), 6);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(bm.o());
        editTextBoldCursor.addTextChangedListener(new c00(this));
        editTextBoldCursor.setOnFocusChangeListener(new yt0(this, (byte) 2));
        editTextBoldCursor.setOnEditorActionListener(new gi((byte) 2));
        addView(editTextBoldCursor, n6f.e(72, 36, 85));
    }

    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    textView.setText(wi6.M0(2131747260, null).toUpperCase());
                }
            } else {
                textView.setText(wi6.M0(2131747259, null).toUpperCase());
            }
        } else {
            textView.setText(wi6.M0(2131747257, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        xo2 xo2Var = this.b;
        xo2Var.d = fp2.p(xo2Var.e.l1, 255);
        xo2Var.a();
        xo2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        dp2 dp2Var = this.f;
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    editTextBoldCursor.setText(String.valueOf(Color.blue(dp2Var.l1)));
                }
            } else {
                editTextBoldCursor.setText(String.valueOf(Color.green(dp2Var.l1)));
            }
        } else {
            editTextBoldCursor.setText(String.valueOf(Color.red(dp2Var.l1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(52.0f), 1073741824));
    }
}
