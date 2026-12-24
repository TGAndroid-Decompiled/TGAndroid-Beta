package defpackage;

import android.content.Context;
public final class jo5 extends p5b {
    public float R0;
    public final int S0;
    public final mo5 T0;

    public jo5(mo5 mo5Var, Context context, int i) {
        super(context);
        this.T0 = mo5Var;
        this.S0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.R0;
    }

    @Override
    public final void setAlpha(float f) {
        this.R0 = f;
        mo5 mo5Var = this.T0;
        p5b[] p5bVarArr = mo5Var.d;
        if (this.S0 == 4) {
            float fullAlpha = p5bVarArr[4].getFullAlpha();
            if (mo5Var.c()) {
                float f2 = mo5Var.i0;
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
        super.setAlpha((1.0f - p5bVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            p5b[] p5bVarArr = this.T0.d;
            if (i < p5bVarArr.length) {
                p5b p5bVar = p5bVarArr[i];
                p5bVar.setAlpha(p5bVar.getAlpha());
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
