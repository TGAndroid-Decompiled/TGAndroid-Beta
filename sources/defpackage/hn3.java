package defpackage;

import android.animation.ValueAnimator;
public final class hn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eq3 b;

    public hn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.b5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                eq3Var.h5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                eq3Var.f5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
