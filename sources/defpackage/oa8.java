package defpackage;

import android.animation.ValueAnimator;
public final class oa8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xb8 b;

    public oa8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                xb8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xb8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xb8Var.X2 = floatValue;
                xb8Var.V2.setTransitionProgress(floatValue);
                return;
            default:
                xb8Var.x0(valueAnimator);
                return;
        }
    }
}
