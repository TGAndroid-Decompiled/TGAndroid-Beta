package defpackage;

import android.animation.ValueAnimator;
public final class hv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sk7 b;

    public hv1(sk7 sk7Var, byte b) {
        this.a = b;
        this.b = sk7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sk7 sk7Var = this.b;
        switch (b) {
            case 0:
                sk7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                sk7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                sk7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
