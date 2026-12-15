package defpackage;

import android.content.Context;
public final class m24 extends a54 {
    public final m54 I;

    public m24(m54 m54Var, Context context) {
        super(m54Var, context, 1);
        this.I = m54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
