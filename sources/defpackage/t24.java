package defpackage;

import android.content.Context;
public final class t24 extends c54 {
    public final o54 I;

    public t24(o54 o54Var, Context context) {
        super(o54Var, context, 2);
        this.I = o54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
