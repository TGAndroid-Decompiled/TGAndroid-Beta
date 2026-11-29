package defpackage;

import android.animation.ValueAnimator;
public final class g78 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x88 b;

    public g78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                x88Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x88Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x88Var.j3 = floatValue;
                x88Var.h3.setTransitionProgress(floatValue);
                return;
            default:
                x88Var.D0(valueAnimator);
                return;
        }
    }
}
