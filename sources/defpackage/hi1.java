package defpackage;

import android.animation.ValueAnimator;
public final class hi1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public boolean b = false;
    public final kp7 c;

    public hi1(kp7 kp7Var, byte b) {
        this.a = b;
        this.c = kp7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                wi1 wi1Var = (wi1) kp7Var;
                wi1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi1Var.n0.invalidate();
                if (!this.b && wi1Var.o0 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 1:
                p68 p68Var = (p68) kp7Var;
                p68Var.Z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p68Var.Y.invalidate();
                if (!this.b && p68Var.Z > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            case 2:
                seb sebVar = (seb) kp7Var;
                sebVar.F2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ceb cebVar = sebVar.E2;
                if (cebVar != null) {
                    cebVar.invalidate();
                }
                if (!this.b && sebVar.F2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
            default:
                stb stbVar = (stb) kp7Var;
                stbVar.k2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                stbVar.j2.invalidate();
                if (!this.b && stbVar.k2 > 0.5f) {
                    this.b = true;
                    return;
                }
                return;
        }
    }
}
