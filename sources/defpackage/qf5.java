package defpackage;

import android.content.Context;
public final class qf5 extends tra {
    public float N0;
    public final int O0;
    public final tf5 P0;

    public qf5(tf5 tf5Var, Context context, int i) {
        super(context);
        this.P0 = tf5Var;
        this.O0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.N0;
    }

    @Override
    public final void setAlpha(float f) {
        this.N0 = f;
        tf5 tf5Var = this.P0;
        tra[] traVarArr = tf5Var.d;
        if (this.O0 == 4) {
            float fullAlpha = traVarArr[4].getFullAlpha();
            if (tf5Var.c()) {
                float f2 = tf5Var.f0;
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
        super.setAlpha((1.0f - traVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            tra[] traVarArr = this.P0.d;
            if (i < traVarArr.length) {
                tra traVar = traVarArr[i];
                traVar.setAlpha(traVar.getAlpha());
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
