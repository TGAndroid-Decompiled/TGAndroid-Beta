package defpackage;

import android.content.Context;
public final class g24 extends o44 {
    public final a54 I;

    public g24(a54 a54Var, Context context) {
        super(a54Var, context, 2);
        this.I = a54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
