package defpackage;

import android.animation.ValueAnimator;
public final class vu1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sj7 b;

    public vu1(sj7 sj7Var, byte b) {
        this.a = b;
        this.b = sj7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sj7 sj7Var = this.b;
        switch (b) {
            case 0:
                sj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                sj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                sj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
