package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hz7 extends iz7 {
    public final l7 M;

    public hz7(Context context) {
        super(context, null);
        l7 l7Var = new l7((byte) 5, context, this);
        this.M = l7Var;
        l7Var.setTextSize(1, 18.0f);
        vub.X(l7Var, xtb.G6, null);
        vub.D(l7Var, xtb.H6, null);
        l7Var.setBackground(null);
        l7Var.setSingleLine(true);
        l7Var.setInputType(1);
        l7Var.setTypeface(Typeface.DEFAULT);
        vub.l(l7Var, 30, xtb.l6, null);
        l7Var.setCursorWidth(1.5f);
        l7Var.setPadding(ol.M(15.0f), 0, ol.M(15.0f), 0);
        e(l7Var);
        addView(l7Var, tye.e(-1, -2, 16));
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
            ve4.g(e, true);
        }
    }
}
