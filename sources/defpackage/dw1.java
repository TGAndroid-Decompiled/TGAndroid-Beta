package defpackage;

import android.animation.ValueAnimator;
public final class dw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kn7 b;

    public dw1(kn7 kn7Var, byte b) {
        this.a = b;
        this.b = kn7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kn7 kn7Var = this.b;
        switch (b) {
            case 0:
                kn7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                kn7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                kn7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
