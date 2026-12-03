package defpackage;

import android.content.Context;
public final class e24 extends g44 {
    public final s44 I;

    public e24(s44 s44Var, Context context) {
        super(s44Var, context, 0);
        this.I = s44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
