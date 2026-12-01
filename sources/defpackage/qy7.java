package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qy7 extends ry7 {
    public final l7 M;

    public qy7(Context context) {
        super(context, null);
        l7 l7Var = new l7((byte) 5, context, this);
        this.M = l7Var;
        l7Var.setTextSize(1, 18.0f);
        aub.X(l7Var, ctb.G6, null);
        aub.D(l7Var, ctb.H6, null);
        l7Var.setBackground(null);
        l7Var.setSingleLine(true);
        l7Var.setInputType(1);
        l7Var.setTypeface(Typeface.DEFAULT);
        aub.l(l7Var, 30, ctb.l6, null);
        l7Var.setCursorWidth(1.5f);
        l7Var.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        e(l7Var);
        addView(l7Var, uxe.e(-1, -2, 16));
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
            ae4.g(e, true);
        }
    }
}
