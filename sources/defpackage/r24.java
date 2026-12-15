package defpackage;

import android.content.Context;
public final class r24 extends a54 {
    public final m54 I;

    public r24(m54 m54Var, Context context) {
        super(m54Var, context, 2);
        this.I = m54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
