package defpackage;

import android.animation.ValueAnimator;
public final class b51 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d51 b;

    public b51(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                d51Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                d51Var.invalidate();
                return;
            case 1:
                d51Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d51Var.invalidate();
                return;
            case 2:
                d51Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d51Var.invalidate();
                return;
            case 3:
                d51Var.getClass();
                d51Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d51Var.invalidate();
                return;
            default:
                d51Var.getClass();
                d51Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d51Var.invalidate();
                return;
        }
    }
}
