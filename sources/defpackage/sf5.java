package defpackage;

import android.content.Context;
public final class sf5 extends ura {
    public float N0;
    public final int O0;
    public final vf5 P0;

    public sf5(vf5 vf5Var, Context context, int i) {
        super(context);
        this.P0 = vf5Var;
        this.O0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.N0;
    }

    @Override
    public final void setAlpha(float f) {
        this.N0 = f;
        vf5 vf5Var = this.P0;
        ura[] uraVarArr = vf5Var.d;
        if (this.O0 == 4) {
            float fullAlpha = uraVarArr[4].getFullAlpha();
            if (vf5Var.c()) {
                float f2 = vf5Var.f0;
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
        super.setAlpha((1.0f - uraVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            ura[] uraVarArr = this.P0.d;
            if (i < uraVarArr.length) {
                ura uraVar = uraVarArr[i];
                uraVar.setAlpha(uraVar.getAlpha());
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
