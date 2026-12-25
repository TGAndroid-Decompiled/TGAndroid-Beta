package defpackage;

import android.content.Context;
public final class fo5 extends q4b {
    public float R0;
    public final int S0;
    public final io5 T0;

    public fo5(io5 io5Var, Context context, int i) {
        super(context);
        this.T0 = io5Var;
        this.S0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.R0;
    }

    @Override
    public final void setAlpha(float f) {
        this.R0 = f;
        io5 io5Var = this.T0;
        q4b[] q4bVarArr = io5Var.d;
        if (this.S0 == 4) {
            float fullAlpha = q4bVarArr[4].getFullAlpha();
            if (io5Var.c()) {
                float f2 = io5Var.i0;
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
        super.setAlpha((1.0f - q4bVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            q4b[] q4bVarArr = this.T0.d;
            if (i < q4bVarArr.length) {
                q4b q4bVar = q4bVarArr[i];
                q4bVar.setAlpha(q4bVar.getAlpha());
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
