package defpackage;

import android.animation.ValueAnimator;
public final class t61 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v61 b;

    public t61(v61 v61Var, byte b) {
        this.a = b;
        this.b = v61Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v61 v61Var = this.b;
        switch (b) {
            case 0:
                v61Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                v61Var.invalidate();
                return;
            case 1:
                v61Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v61Var.invalidate();
                return;
            case 2:
                v61Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v61Var.invalidate();
                return;
            case 3:
                v61Var.getClass();
                v61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v61Var.invalidate();
                return;
            default:
                v61Var.getClass();
                v61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v61Var.invalidate();
                return;
        }
    }
}
