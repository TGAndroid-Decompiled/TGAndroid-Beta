package defpackage;

import android.animation.ValueAnimator;
public final class i61 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k61 b;

    public i61(k61 k61Var, byte b) {
        this.a = b;
        this.b = k61Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k61 k61Var = this.b;
        switch (b) {
            case 0:
                k61Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                k61Var.invalidate();
                return;
            case 1:
                k61Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k61Var.invalidate();
                return;
            case 2:
                k61Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k61Var.invalidate();
                return;
            case 3:
                k61Var.getClass();
                k61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k61Var.invalidate();
                return;
            default:
                k61Var.getClass();
                k61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k61Var.invalidate();
                return;
        }
    }
}
