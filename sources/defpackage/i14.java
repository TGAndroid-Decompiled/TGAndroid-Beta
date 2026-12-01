package defpackage;

import android.content.Context;
public final class i14 extends k34 {
    public final w34 I;

    public i14(w34 w34Var, Context context) {
        super(w34Var, context, 0);
        this.I = w34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
