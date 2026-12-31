package defpackage;

import android.content.Context;
public final class sf5 extends kpa {
    public float R0;
    public final int S0;
    public final vf5 T0;

    public sf5(vf5 vf5Var, Context context, int i) {
        super(context);
        this.T0 = vf5Var;
        this.S0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.R0;
    }

    @Override
    public final void setAlpha(float f) {
        this.R0 = f;
        vf5 vf5Var = this.T0;
        kpa[] kpaVarArr = vf5Var.d;
        if (this.S0 == 4) {
            float fullAlpha = kpaVarArr[4].getFullAlpha();
            if (vf5Var.c()) {
                float f2 = vf5Var.i0;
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
        super.setAlpha((1.0f - kpaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            kpa[] kpaVarArr = this.T0.d;
            if (i < kpaVarArr.length) {
                kpa kpaVar = kpaVarArr[i];
                kpaVar.setAlpha(kpaVar.getAlpha());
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
