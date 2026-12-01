package defpackage;

import android.content.Context;
public final class c14 extends l34 {
    public final x34 I;

    public c14(x34 x34Var, Context context) {
        super(x34Var, context, 2);
        this.I = x34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
