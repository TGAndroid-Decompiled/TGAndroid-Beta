package defpackage;

import android.content.Context;
public final class e24 extends m44 {
    public final y44 I;

    public e24(y44 y44Var, Context context) {
        super(y44Var, context, 2);
        this.I = y44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
