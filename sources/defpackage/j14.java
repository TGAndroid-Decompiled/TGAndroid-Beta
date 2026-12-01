package defpackage;

import android.content.Context;
public final class j14 extends l34 {
    public final x34 I;

    public j14(x34 x34Var, Context context) {
        super(x34Var, context, 0);
        this.I = x34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
