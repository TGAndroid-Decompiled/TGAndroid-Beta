package defpackage;

import android.animation.ValueAnimator;
public final class vu1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pi7 b;

    public vu1(pi7 pi7Var, byte b) {
        this.a = b;
        this.b = pi7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pi7 pi7Var = this.b;
        switch (b) {
            case 0:
                pi7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                pi7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                pi7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
