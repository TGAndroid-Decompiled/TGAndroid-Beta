package defpackage;

import android.content.Context;
public final class gi5 extends vva {
    public float O0;
    public final int P0;
    public final ji5 Q0;

    public gi5(ji5 ji5Var, Context context, int i) {
        super(context);
        this.Q0 = ji5Var;
        this.P0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.O0;
    }

    @Override
    public final void setAlpha(float f) {
        this.O0 = f;
        ji5 ji5Var = this.Q0;
        vva[] vvaVarArr = ji5Var.d;
        if (this.P0 == 4) {
            float fullAlpha = vvaVarArr[4].getFullAlpha();
            if (ji5Var.c()) {
                float f2 = ji5Var.f0;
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
        super.setAlpha((1.0f - vvaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            vva[] vvaVarArr = this.Q0.d;
            if (i < vvaVarArr.length) {
                vva vvaVar = vvaVarArr[i];
                vvaVar.setAlpha(vvaVar.getAlpha());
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
