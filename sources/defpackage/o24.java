package defpackage;

import android.content.Context;
public final class o24 extends c54 {
    public final o54 I;

    public o24(o54 o54Var, Context context) {
        super(o54Var, context, 1);
        this.I = o54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
