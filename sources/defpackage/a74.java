package defpackage;

import android.content.Context;
public final class a74 extends b94 {
    public final n94 L;

    public a74(n94 n94Var, Context context) {
        super(n94Var, context, 0);
        this.L = n94Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.B0.invalidate();
        }
    }
}
