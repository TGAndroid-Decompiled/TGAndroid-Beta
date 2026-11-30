package defpackage;

import android.content.Context;
public final class uc5 extends qoa {
    public float N0;
    public final int O0;
    public final xc5 P0;

    public uc5(xc5 xc5Var, Context context, int i) {
        super(context);
        this.P0 = xc5Var;
        this.O0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.N0;
    }

    @Override
    public final void setAlpha(float f) {
        this.N0 = f;
        xc5 xc5Var = this.P0;
        qoa[] qoaVarArr = xc5Var.d;
        if (this.O0 == 4) {
            float fullAlpha = qoaVarArr[4].getFullAlpha();
            if (xc5Var.c()) {
                float f2 = xc5Var.f0;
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
        super.setAlpha((1.0f - qoaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            qoa[] qoaVarArr = this.P0.d;
            if (i < qoaVarArr.length) {
                qoa qoaVar = qoaVarArr[i];
                qoaVar.setAlpha(qoaVar.getAlpha());
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void setTranslationY(float f) {
        if (this.O0 == 4 && getFullAlpha() > 0.0f) {
            f = 0.0f;
        }
        super.setTranslationY(f);
    }
}
