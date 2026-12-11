package defpackage;

import android.animation.ValueAnimator;
public final class aw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xm7 b;

    public aw1(xm7 xm7Var, byte b) {
        this.a = b;
        this.b = xm7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xm7 xm7Var = this.b;
        switch (b) {
            case 0:
                xm7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                xm7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xm7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
