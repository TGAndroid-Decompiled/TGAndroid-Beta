package defpackage;

import android.content.Context;
public final class a34 extends c54 {
    public final o54 I;

    public a34(o54 o54Var, Context context) {
        super(o54Var, context, 0);
        this.I = o54Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
