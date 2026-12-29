package defpackage;

import android.content.Context;
public final class ri5 extends bwa {
    public float R0;
    public final int S0;
    public final ui5 T0;

    public ri5(ui5 ui5Var, Context context, int i) {
        super(context);
        this.T0 = ui5Var;
        this.S0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.R0;
    }

    @Override
    public final void setAlpha(float f) {
        this.R0 = f;
        ui5 ui5Var = this.T0;
        bwa[] bwaVarArr = ui5Var.d;
        if (this.S0 == 4) {
            float fullAlpha = bwaVarArr[4].getFullAlpha();
            if (ui5Var.c()) {
                float f2 = ui5Var.i0;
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
        super.setAlpha((1.0f - bwaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            bwa[] bwaVarArr = this.T0.d;
            if (i < bwaVarArr.length) {
                bwa bwaVar = bwaVarArr[i];
                bwaVar.setAlpha(bwaVar.getAlpha());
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
