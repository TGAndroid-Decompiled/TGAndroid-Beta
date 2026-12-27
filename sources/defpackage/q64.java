package defpackage;

import android.content.Context;
public final class q64 extends x84 {
    public final j94 L;

    public q64(j94 j94Var, Context context) {
        super(j94Var, context, 2);
        this.L = j94Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.L.k0.invalidate();
        }
    }
}
