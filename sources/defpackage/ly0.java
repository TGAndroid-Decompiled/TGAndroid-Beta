package defpackage;

import android.animation.ValueAnimator;
public final class ly0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sy0 b;

    public ly0(sy0 sy0Var, byte b) {
        this.a = b;
        this.b = sy0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                sy0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy0Var.invalidate();
                return;
            case 1:
                sy0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                sy0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy0Var.invalidate();
                return;
        }
    }
}
