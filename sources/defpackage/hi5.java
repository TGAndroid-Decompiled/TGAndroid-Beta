package defpackage;

import android.content.Context;
public final class hi5 extends wva {
    public float O0;
    public final int P0;
    public final ki5 Q0;

    public hi5(ki5 ki5Var, Context context, int i) {
        super(context);
        this.Q0 = ki5Var;
        this.P0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.O0;
    }

    @Override
    public final void setAlpha(float f) {
        this.O0 = f;
        ki5 ki5Var = this.Q0;
        wva[] wvaVarArr = ki5Var.d;
        if (this.P0 == 4) {
            float fullAlpha = wvaVarArr[4].getFullAlpha();
            if (ki5Var.c()) {
                float f2 = ki5Var.f0;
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
        super.setAlpha((1.0f - wvaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            wva[] wvaVarArr = this.Q0.d;
            if (i < wvaVarArr.length) {
                wva wvaVar = wvaVarArr[i];
                wvaVar.setAlpha(wvaVar.getAlpha());
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void setTranslationY(float f) {
        if (this.P0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
