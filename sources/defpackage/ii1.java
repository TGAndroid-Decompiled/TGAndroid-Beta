package defpackage;

import android.animation.ValueAnimator;
public final class ii1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final zr7 c;

    public ii1(zr7 zr7Var, byte b) {
        this.a = b;
        this.c = zr7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                xi1 xi1Var = (xi1) zr7Var;
                xi1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi1Var.n0.invalidate();
                if (!this.b && xi1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                g98 g98Var = (g98) zr7Var;
                g98Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g98Var.Y.invalidate();
                if (!this.b && g98Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                nhb nhbVar = (nhb) zr7Var;
                nhbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xgb xgbVar = nhbVar.E2;
                if (xgbVar != null) {
                    xgbVar.invalidate();
                }
                if (!this.b && nhbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                mwb mwbVar = (mwb) zr7Var;
                mwbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mwbVar.j2.invalidate();
                if (!this.b && mwbVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
