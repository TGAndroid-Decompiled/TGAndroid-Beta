package defpackage;

import android.content.Context;
public final class v54 extends w74 {
    public final i84 L;

    public v54(i84 i84Var, Context context) {
        super(i84Var, context, 0);
        this.L = i84Var;
    }

    @Override
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.B0.invalidate();
        }
    }
}
