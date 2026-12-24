package defpackage;

import android.content.Context;
public final class c74 extends d94 {
    public final p94 L;

    public c74(p94 p94Var, Context context) {
        super(p94Var, context, 0);
        this.L = p94Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.B0.invalidate();
        }
    }
}
