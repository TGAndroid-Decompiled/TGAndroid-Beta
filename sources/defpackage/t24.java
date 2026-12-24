package defpackage;

import android.content.Context;
public final class t24 extends b54 {
    public final n54 I;

    public t24(n54 n54Var, Context context) {
        super(n54Var, context, 2);
        this.I = n54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
