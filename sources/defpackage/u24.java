package defpackage;

import android.content.Context;
public final class u24 extends d54 {
    public final p54 I;

    public u24(p54 p54Var, Context context) {
        super(p54Var, context, 2);
        this.I = p54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
