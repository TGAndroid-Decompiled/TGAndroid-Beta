package defpackage;

import android.animation.ValueAnimator;
public final class b81 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d81 b;

    public b81(d81 d81Var, byte b) {
        this.a = b;
        this.b = d81Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d81 d81Var = this.b;
        switch (b) {
            case 0:
                d81Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                d81Var.invalidate();
                return;
            case 1:
                d81Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d81Var.invalidate();
                return;
            case 2:
                d81Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d81Var.invalidate();
                return;
            case 3:
                d81Var.getClass();
                d81Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d81Var.invalidate();
                return;
            default:
                d81Var.getClass();
                d81Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d81Var.invalidate();
                return;
        }
    }
}
