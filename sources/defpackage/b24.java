package defpackage;

import android.content.Context;
public final class b24 extends k44 {
    public final w44 I;

    public b24(w44 w44Var, Context context) {
        super(w44Var, context, 2);
        this.I = w44Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
