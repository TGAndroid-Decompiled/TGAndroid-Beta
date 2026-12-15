package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a38 extends b38 {
    public final n7 M;

    public a38(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.M = n7Var;
        n7Var.setTextSize(1, 18.0f);
        izb.X(n7Var, gyb.A6, null);
        izb.D(n7Var, gyb.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        izb.l(n7Var, 30, gyb.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, l3f.e(-1, -2, 16));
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
            cg4.g(e, true);
        }
    }
}
