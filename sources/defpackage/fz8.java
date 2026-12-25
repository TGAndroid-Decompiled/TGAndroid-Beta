package defpackage;

import android.animation.ValueAnimator;
public final class fz8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final iz8 b;

    public fz8(iz8 iz8Var, byte b) {
        this.a = b;
        this.b = iz8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iz8 iz8Var = this.b;
        switch (b) {
            case 0:
                iz8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iz8Var.c(true);
                return;
            default:
                iz8Var.getClass();
                iz8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iz8Var.c(true);
                return;
        }
    }
}
