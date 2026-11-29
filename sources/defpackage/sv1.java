package defpackage;

import android.animation.ValueAnimator;
public final class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lj7 b;

    public sv1(lj7 lj7Var, byte b) {
        this.a = b;
        this.b = lj7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                lj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                lj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
