package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class l08 extends m08 {
    public final n7 P;

    public l08(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.P = n7Var;
        n7Var.setTextSize(1, 18.0f);
        bwe.X(n7Var, ave.A6, null);
        bwe.D(n7Var, ave.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        bwe.l(n7Var, 30, ave.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, g2i.e(-1, -2, 16));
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
            qe4.g(e, true);
        }
    }
}
