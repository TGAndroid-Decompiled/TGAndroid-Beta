package defpackage;

import android.content.Context;
public final class r14 extends f44 {
    public final r44 I;

    public r14(r44 r44Var, Context context) {
        super(r44Var, context, 1);
        this.I = r44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
