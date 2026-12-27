package defpackage;

import android.content.Context;
public final class ao5 extends i5b {
    public float R0;
    public final int S0;
    public final do5 T0;

    public ao5(do5 do5Var, Context context, int i) {
        super(context);
        this.T0 = do5Var;
        this.S0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.R0;
    }

    @Override
    public final void setAlpha(float f) {
        this.R0 = f;
        do5 do5Var = this.T0;
        i5b[] i5bVarArr = do5Var.d;
        if (this.S0 == 4) {
            float fullAlpha = i5bVarArr[4].getFullAlpha();
            if (do5Var.c()) {
                float f2 = do5Var.i0;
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
        super.setAlpha((1.0f - i5bVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            i5b[] i5bVarArr = this.T0.d;
            if (i < i5bVarArr.length) {
                i5b i5bVar = i5bVarArr[i];
                i5bVar.setAlpha(i5bVar.getAlpha());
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
