package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ca8 extends da8 {
    public final n7 P;

    public ca8(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.P = n7Var;
        n7Var.setTextSize(1, 18.0f);
        f8c.X(n7Var, d7c.A6, null);
        f8c.D(n7Var, d7c.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        f8c.l(n7Var, 30, d7c.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, eff.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.P;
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
            rk4.g(e, true);
        }
    }
}
