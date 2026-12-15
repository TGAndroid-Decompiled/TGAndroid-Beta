package defpackage;

import android.content.Context;
public final class ji5 extends yva {
    public float O0;
    public final int P0;
    public final mi5 Q0;

    public ji5(mi5 mi5Var, Context context, int i) {
        super(context);
        this.Q0 = mi5Var;
        this.P0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.O0;
    }

    @Override
    public final void setAlpha(float f) {
        this.O0 = f;
        mi5 mi5Var = this.Q0;
        yva[] yvaVarArr = mi5Var.d;
        if (this.P0 == 4) {
            float fullAlpha = yvaVarArr[4].getFullAlpha();
            if (mi5Var.c()) {
                float f2 = mi5Var.f0;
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
        super.setAlpha((1.0f - yvaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            yva[] yvaVarArr = this.Q0.d;
            if (i < yvaVarArr.length) {
                yva yvaVar = yvaVarArr[i];
                yvaVar.setAlpha(yvaVar.getAlpha());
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
