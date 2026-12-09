package defpackage;

import android.content.Context;
public final class jh5 extends qua {
    public float O0;
    public final int P0;
    public final mh5 Q0;

    public jh5(mh5 mh5Var, Context context, int i) {
        super(context);
        this.Q0 = mh5Var;
        this.P0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.O0;
    }

    @Override
    public final void setAlpha(float f) {
        this.O0 = f;
        mh5 mh5Var = this.Q0;
        qua[] quaVarArr = mh5Var.d;
        if (this.P0 == 4) {
            float fullAlpha = quaVarArr[4].getFullAlpha();
            if (mh5Var.c()) {
                float f2 = mh5Var.f0;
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
        super.setAlpha((1.0f - quaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            qua[] quaVarArr = this.Q0.d;
            if (i < quaVarArr.length) {
                qua quaVar = quaVarArr[i];
                quaVar.setAlpha(quaVar.getAlpha());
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
