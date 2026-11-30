package defpackage;

import android.content.Context;
public final class m04 extends o24 {
    public final a34 I;

    public m04(a34 a34Var, Context context) {
        super(a34Var, context, 0);
        this.I = a34Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
