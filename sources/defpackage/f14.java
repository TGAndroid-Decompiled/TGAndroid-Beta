package defpackage;

import android.content.Context;
public final class f14 extends h34 {
    public final t34 I;

    public f14(t34 t34Var, Context context) {
        super(t34Var, context, 0);
        this.I = t34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
