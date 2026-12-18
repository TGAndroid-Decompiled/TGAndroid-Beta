package defpackage;

import android.animation.ValueAnimator;
public final class hk8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xl8 b;

    public hk8(xl8 xl8Var, byte b) {
        this.a = b;
        this.b = xl8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                xl8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xl8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xl8Var.X2 = floatValue;
                xl8Var.V2.setTransitionProgress(floatValue);
                return;
            default:
                xl8Var.x0(valueAnimator);
                return;
        }
    }
}
