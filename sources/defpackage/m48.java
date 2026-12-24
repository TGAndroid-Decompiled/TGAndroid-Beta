package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m48 extends n48 {
    public final n7 M;

    public m48(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.M = n7Var;
        n7Var.setTextSize(1, 18.0f);
        r1c.X(n7Var, p0c.A6, null);
        r1c.D(n7Var, p0c.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        r1c.l(n7Var, 30, p0c.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, o6f.e(-1, -2, 16));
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
            zf4.g(e, true);
        }
    }
}
