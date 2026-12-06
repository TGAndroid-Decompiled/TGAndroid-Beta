package defpackage;

import android.content.Context;
public final class fg5 extends tta {
    public float O0;
    public final int P0;
    public final ig5 Q0;

    public fg5(ig5 ig5Var, Context context, int i) {
        super(context);
        this.Q0 = ig5Var;
        this.P0 = i;
    }

    @Override
    public final float getAlpha() {
        return this.O0;
    }

    @Override
    public final void setAlpha(float f) {
        this.O0 = f;
        ig5 ig5Var = this.Q0;
        tta[] ttaVarArr = ig5Var.d;
        if (this.P0 == 4) {
            float fullAlpha = ttaVarArr[4].getFullAlpha();
            if (ig5Var.c()) {
                float f2 = ig5Var.f0;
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
        super.setAlpha((1.0f - ttaVarArr[4].getFullAlpha()) * f);
    }

    @Override
    public final void setFullAlpha(float f) {
        super.setFullAlpha(f);
        int i = 0;
        while (true) {
            tta[] ttaVarArr = this.Q0.d;
            if (i < ttaVarArr.length) {
                tta ttaVar = ttaVarArr[i];
                ttaVar.setAlpha(ttaVar.getAlpha());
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
