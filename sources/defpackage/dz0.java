package defpackage;

import android.animation.ValueAnimator;
public final class dz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kz0 b;

    public dz0(kz0 kz0Var, byte b) {
        this.a = b;
        this.b = kz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kz0 kz0Var = this.b;
        switch (b) {
            case 0:
                kz0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kz0Var.invalidate();
                return;
            case 1:
                kz0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                kz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kz0Var.invalidate();
                return;
        }
    }
}
