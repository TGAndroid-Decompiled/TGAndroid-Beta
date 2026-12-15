package defpackage;

import android.content.Context;
public final class b34 extends d54 {
    public final p54 I;

    public b34(p54 p54Var, Context context) {
        super(p54Var, context, 0);
        this.I = p54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
