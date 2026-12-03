package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class gz7 extends hz7 {
    public final l7 M;

    public gz7(Context context) {
        super(context, null);
        l7 l7Var = new l7((byte) 5, context, this);
        this.M = l7Var;
        l7Var.setTextSize(1, 18.0f);
        uub.X(l7Var, wtb.G6, null);
        uub.D(l7Var, wtb.H6, null);
        l7Var.setBackground(null);
        l7Var.setSingleLine(true);
        l7Var.setInputType(1);
        l7Var.setTypeface(Typeface.DEFAULT);
        uub.l(l7Var, 30, wtb.l6, null);
        l7Var.setCursorWidth(1.5f);
        l7Var.setPadding(ol.M(15.0f), 0, ol.M(15.0f), 0);
        e(l7Var);
        addView(l7Var, sye.e(-1, -2, 16));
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
            ue4.g(e, true);
        }
    }
}
