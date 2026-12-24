package defpackage;

import android.content.Context;
public final class o24 extends b54 {
    public final n54 I;

    public o24(n54 n54Var, Context context) {
        super(n54Var, context, 1);
        this.I = n54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
