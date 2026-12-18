package defpackage;

import android.content.Context;
public final class p54 extends w74 {
    public final i84 L;

    public p54(i84 i84Var, Context context) {
        super(i84Var, context, 2);
        this.L = i84Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.L.k0.invalidate();
        }
    }
}
