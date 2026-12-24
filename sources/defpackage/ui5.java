package defpackage;

import android.content.Context;
public final class ui5 extends xxa {
    public float O0;
    public final int P0;
    public final xi5 Q0;

    public ui5(xi5 xi5Var, Context context, int i) {
        super(context);
        this.Q0 = xi5Var;
        this.P0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.O0;
    }

    @Override
    public final void setAlpha(float f) {
        this.O0 = f;
        xi5 xi5Var = this.Q0;
        xxa[] xxaVarArr = xi5Var.d;
        if (this.P0 == 4) {
            float fullAlpha = xxaVarArr[4].getFullAlpha();
            if (xi5Var.c()) {
                float f2 = xi5Var.f0;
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
        super.setAlpha((1.0f - xxaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            xxa[] xxaVarArr = this.Q0.d;
            if (i < xxaVarArr.length) {
                xxa xxaVar = xxaVarArr[i];
                xxaVar.setAlpha(xxaVar.getAlpha());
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
