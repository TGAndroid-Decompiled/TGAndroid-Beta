package defpackage;

import android.content.Context;
public final class pi5 extends hua {
    public float R0;
    public final int S0;
    public final si5 T0;

    public pi5(si5 si5Var, Context context, int i) {
        super(context);
        this.T0 = si5Var;
        this.S0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.R0;
    }

    @Override
    public final void setAlpha(float f) {
        this.R0 = f;
        si5 si5Var = this.T0;
        hua[] huaVarArr = si5Var.d;
        if (this.S0 == 4) {
            float fullAlpha = huaVarArr[4].getFullAlpha();
            if (si5Var.c()) {
                float f2 = si5Var.i0;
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
        super.setAlpha((1.0f - huaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            hua[] huaVarArr = this.T0.d;
            if (i < huaVarArr.length) {
                hua huaVar = huaVarArr[i];
                huaVar.setAlpha(huaVar.getAlpha());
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
