package defpackage;

import android.content.Context;
public final class t04 extends h34 {
    public final t34 I;

    public t04(t34 t34Var, Context context) {
        super(t34Var, context, 1);
        this.I = t34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
