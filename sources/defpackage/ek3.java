package defpackage;

import android.animation.ValueAnimator;
public final class ek3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zm3 b;

    public ek3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.b5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                zm3Var.h5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                zm3Var.f5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
