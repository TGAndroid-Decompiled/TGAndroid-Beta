package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q18 extends r18 {
    public final n7 M;

    public q18(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.M = n7Var;
        n7Var.setTextSize(1, 18.0f);
        hxb.X(n7Var, jwb.G6, null);
        hxb.D(n7Var, jwb.H6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        hxb.l(n7Var, 30, jwb.l6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(am.M(15.0f), 0, am.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, b1f.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.M;
    }

    public void setHint(String str) {
        setText(str);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
