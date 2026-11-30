package defpackage;

import android.content.Context;
public final class c04 extends l24 {
    public final x24 I;

    public c04(x24 x24Var, Context context) {
        super(x24Var, context, 2);
        this.I = x24Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
