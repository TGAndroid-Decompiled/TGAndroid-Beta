package defpackage;

import android.content.Context;
public final class b14 extends k34 {
    public final w34 I;

    public b14(w34 w34Var, Context context) {
        super(w34Var, context, 2);
        this.I = w34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
