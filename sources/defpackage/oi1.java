package defpackage;

import android.animation.ValueAnimator;
public final class oi1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final ut7 c;

    public oi1(ut7 ut7Var, byte b) {
        this.a = b;
        this.c = ut7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                dj1 dj1Var = (dj1) ut7Var;
                dj1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dj1Var.n0.invalidate();
                if (!this.b && dj1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                wa8 wa8Var = (wa8) ut7Var;
                wa8Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wa8Var.Y.invalidate();
                if (!this.b && wa8Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                kjb kjbVar = (kjb) ut7Var;
                kjbVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uib uibVar = kjbVar.E2;
                if (uibVar != null) {
                    uibVar.invalidate();
                }
                if (!this.b && kjbVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                jyb jybVar = (jyb) ut7Var;
                jybVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jybVar.j2.invalidate();
                if (!this.b && jybVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
