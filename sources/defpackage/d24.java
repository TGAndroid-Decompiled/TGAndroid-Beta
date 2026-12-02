package defpackage;

import android.content.Context;
public final class d24 extends f44 {
    public final r44 I;

    public d24(r44 r44Var, Context context) {
        super(r44Var, context, 0);
        this.I = r44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
