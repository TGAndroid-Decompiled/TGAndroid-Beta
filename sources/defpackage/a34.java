package defpackage;

import android.content.Context;
public final class a34 extends b54 {
    public final n54 I;

    public a34(n54 n54Var, Context context) {
        super(n54Var, context, 0);
        this.I = n54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
