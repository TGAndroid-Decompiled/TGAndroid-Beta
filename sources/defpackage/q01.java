package defpackage;

import android.animation.ValueAnimator;
public final class q01 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x01 b;

    public q01(x01 x01Var, byte b) {
        this.a = b;
        this.b = x01Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x01 x01Var = this.b;
        switch (b) {
            case 0:
                x01Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x01Var.invalidate();
                return;
            case 1:
                x01Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                x01Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x01Var.invalidate();
                return;
        }
    }
}
