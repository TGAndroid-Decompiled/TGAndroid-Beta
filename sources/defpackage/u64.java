package defpackage;

import android.content.Context;
public final class u64 extends b94 {
    public final n94 L;

    public u64(n94 n94Var, Context context) {
        super(n94Var, context, 2);
        this.L = n94Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.L.k0.invalidate();
        }
    }
}
