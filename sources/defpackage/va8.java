package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class va8 extends wa8 {
    public final n7 P;

    public va8(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.P = n7Var;
        n7Var.setTextSize(1, 18.0f);
        qsd.X(n7Var, ord.A6, null);
        qsd.D(n7Var, ord.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        qsd.l(n7Var, 30, ord.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, tzg.e(-1, -2, 16));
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
            mk4.g(e, true);
        }
    }
}
