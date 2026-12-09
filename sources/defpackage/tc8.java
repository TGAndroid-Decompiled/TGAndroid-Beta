package defpackage;

import android.animation.ValueAnimator;
public final class tc8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ie8 b;

    public tc8(ie8 ie8Var, byte b) {
        this.a = b;
        this.b = ie8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                ie8Var.h2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ie8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ie8Var.T2 = floatValue;
                ie8Var.R2.setTransitionProgress(floatValue);
                return;
            default:
                ie8Var.x0(valueAnimator);
                return;
        }
    }
}
