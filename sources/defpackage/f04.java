package defpackage;

import android.content.Context;
public final class f04 extends o24 {
    public final a34 I;

    public f04(a34 a34Var, Context context) {
        super(a34Var, context, 2);
        this.I = a34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
