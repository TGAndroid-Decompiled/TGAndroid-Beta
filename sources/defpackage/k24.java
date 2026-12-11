package defpackage;

import android.content.Context;
public final class k24 extends m44 {
    public final y44 I;

    public k24(y44 y44Var, Context context) {
        super(y44Var, context, 0);
        this.I = y44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
