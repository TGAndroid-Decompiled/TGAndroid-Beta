package defpackage;

import android.content.Context;
public final class ei5 extends sva {
    public float O0;
    public final int P0;
    public final hi5 Q0;

    public ei5(hi5 hi5Var, Context context, int i) {
        super(context);
        this.Q0 = hi5Var;
        this.P0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.O0;
    }

    @Override
    public final void setAlpha(float f) {
        this.O0 = f;
        hi5 hi5Var = this.Q0;
        sva[] svaVarArr = hi5Var.d;
        if (this.P0 == 4) {
            float fullAlpha = svaVarArr[4].getFullAlpha();
            if (hi5Var.c()) {
                float f2 = hi5Var.f0;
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
        super.setAlpha((1.0f - svaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            sva[] svaVarArr = this.Q0.d;
            if (i < svaVarArr.length) {
                sva svaVar = svaVarArr[i];
                svaVar.setAlpha(svaVar.getAlpha());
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
