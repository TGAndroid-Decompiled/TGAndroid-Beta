package defpackage;

import android.content.Context;
public final class r64 extends d94 {
    public final p94 L;

    public r64(p94 p94Var, Context context) {
        super(p94Var, context, 1);
        this.L = p94Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.N.invalidate();
        }
    }
}
