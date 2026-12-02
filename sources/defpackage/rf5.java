package defpackage;

import android.content.Context;
public final class rf5 extends ura {
    public float N0;
    public final int O0;
    public final uf5 P0;

    public rf5(uf5 uf5Var, Context context, int i) {
        super(context);
        this.P0 = uf5Var;
        this.O0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.N0;
    }

    @Override
    public final void setAlpha(float f) {
        this.N0 = f;
        uf5 uf5Var = this.P0;
        ura[] uraVarArr = uf5Var.d;
        if (this.O0 == 4) {
            float fullAlpha = uraVarArr[4].getFullAlpha();
            if (uf5Var.c()) {
                float f2 = uf5Var.f0;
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
