package defpackage;

import android.content.Context;
public final class qd5 extends yoa {
    public float N0;
    public final int O0;
    public final td5 P0;

    public qd5(td5 td5Var, Context context, int i) {
        super(context);
        this.P0 = td5Var;
        this.O0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.N0;
    }

    @Override
    public final void setAlpha(float f) {
        this.N0 = f;
        td5 td5Var = this.P0;
        yoa[] yoaVarArr = td5Var.d;
        if (this.O0 == 4) {
            float fullAlpha = yoaVarArr[4].getFullAlpha();
            if (td5Var.c()) {
                float f2 = td5Var.f0;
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
        super.setAlpha((1.0f - yoaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            yoa[] yoaVarArr = this.P0.d;
            if (i < yoaVarArr.length) {
                yoa yoaVar = yoaVarArr[i];
                yoaVar.setAlpha(yoaVar.getAlpha());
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
