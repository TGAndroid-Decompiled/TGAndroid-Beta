package defpackage;

import android.content.Context;
public final class i24 extends k44 {
    public final w44 I;

    public i24(w44 w44Var, Context context) {
        super(w44Var, context, 0);
        this.I = w44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
