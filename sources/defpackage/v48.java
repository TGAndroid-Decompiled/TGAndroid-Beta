package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class v48 extends w48 {
    public final l7 P;

    public v48(Context context) {
        super(context, null);
        l7 l7Var = new l7((byte) 5, context, this);
        this.P = l7Var;
        l7Var.setTextSize(1, 18.0f);
        ane.X(l7Var, yle.A6, null);
        ane.D(l7Var, yle.B6, null);
        l7Var.setBackground(null);
        l7Var.setSingleLine(true);
        l7Var.setInputType(1);
        l7Var.setTypeface(Typeface.DEFAULT);
        ane.l(l7Var, 30, yle.f6, null);
        l7Var.setCursorWidth(1.5f);
        l7Var.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        e(l7Var);
        addView(l7Var, euh.e(-1, -2, 16));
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
            ug4.g(e, true);
        }
    }
}
