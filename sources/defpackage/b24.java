package defpackage;

import android.content.Context;
public final class b24 extends o44 {
    public final a54 I;

    public b24(a54 a54Var, Context context) {
        super(a54Var, context, 1);
        this.I = a54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
