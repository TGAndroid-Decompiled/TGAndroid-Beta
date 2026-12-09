package defpackage;

import android.content.Context;
public final class m24 extends o44 {
    public final a54 I;

    public m24(a54 a54Var, Context context) {
        super(a54Var, context, 0);
        this.I = a54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
