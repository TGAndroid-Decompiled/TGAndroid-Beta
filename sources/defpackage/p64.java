package defpackage;

import android.content.Context;
public final class p64 extends b94 {
    public final n94 L;

    public p64(n94 n94Var, Context context) {
        super(n94Var, context, 1);
        this.L = n94Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.N.invalidate();
        }
    }
}
