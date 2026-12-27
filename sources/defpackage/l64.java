package defpackage;

import android.content.Context;
public final class l64 extends x84 {
    public final j94 L;

    public l64(j94 j94Var, Context context) {
        super(j94Var, context, 1);
        this.L = j94Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.N.invalidate();
        }
    }
}
