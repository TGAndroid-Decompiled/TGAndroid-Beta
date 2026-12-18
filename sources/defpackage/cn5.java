package defpackage;

import android.content.Context;
public final class cn5 extends t3b {
    public float R0;
    public final int S0;
    public final fn5 T0;

    public cn5(fn5 fn5Var, Context context, int i) {
        super(context);
        this.T0 = fn5Var;
        this.S0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.R0;
    }

    @Override
    public final void setAlpha(float f) {
        this.R0 = f;
        fn5 fn5Var = this.T0;
        t3b[] t3bVarArr = fn5Var.d;
        if (this.S0 == 4) {
            float fullAlpha = t3bVarArr[4].getFullAlpha();
            if (fn5Var.c()) {
                float f2 = fn5Var.i0;
                if (f2 > 0.0f) {
                    super.setAlpha(1.0f - f2);
                    return;
                }
            }
            if (fullAlpha > 0.0f) {
                super.setAlpha(Math.max(f, fullAlpha));
                return;
            } else {
                super.setAlpha(f);
                return;
            }
        }
        super.setAlpha((1.0f - t3bVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            t3b[] t3bVarArr = this.T0.d;
            if (i < t3bVarArr.length) {
                t3b t3bVar = t3bVarArr[i];
                t3bVar.setAlpha(t3bVar.getAlpha());
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void setTranslationY(float f) {
        if (this.S0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
