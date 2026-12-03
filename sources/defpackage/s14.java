package defpackage;

import android.content.Context;
public final class s14 extends g44 {
    public final s44 I;

    public s14(s44 s44Var, Context context) {
        super(s44Var, context, 1);
        this.I = s44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
