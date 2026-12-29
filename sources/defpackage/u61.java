package defpackage;

import android.animation.ValueAnimator;
public final class u61 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final w61 b;

    public u61(w61 w61Var, byte b) {
        this.a = b;
        this.b = w61Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w61 w61Var = this.b;
        switch (b) {
            case 0:
                w61Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                w61Var.invalidate();
                return;
            case 1:
                w61Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w61Var.invalidate();
                return;
            case 2:
                w61Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w61Var.invalidate();
                return;
            case 3:
                w61Var.getClass();
                w61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w61Var.invalidate();
                return;
            default:
                w61Var.getClass();
                w61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w61Var.invalidate();
                return;
        }
    }
}
