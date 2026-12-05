package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p08 extends q08 {
    public final m7 M;

    public p08(Context context) {
        super(context, null);
        m7 m7Var = new m7((byte) 5, context, this);
        this.M = m7Var;
        m7Var.setTextSize(1, 18.0f);
        jwb.X(m7Var, lvb.G6, null);
        jwb.D(m7Var, lvb.H6, null);
        m7Var.setBackground(null);
        m7Var.setSingleLine(true);
        m7Var.setInputType(1);
        m7Var.setTypeface(Typeface.DEFAULT);
        jwb.l(m7Var, 30, lvb.l6, null);
        m7Var.setCursorWidth(1.5f);
        m7Var.setPadding(pl.M(15.0f), 0, pl.M(15.0f), 0);
        e(m7Var);
        addView(m7Var, j0f.e(-1, -2, 16));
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
            ef4.g(e, true);
        }
    }
}
