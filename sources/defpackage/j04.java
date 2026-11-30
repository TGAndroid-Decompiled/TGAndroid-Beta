package defpackage;

import android.content.Context;
public final class j04 extends l24 {
    public final x24 I;

    public j04(x24 x24Var, Context context) {
        super(x24Var, context, 0);
        this.I = x24Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
