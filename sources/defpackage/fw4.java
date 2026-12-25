package defpackage;

import android.animation.ValueAnimator;
public final class fw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hw4 b;

    public fw4(hw4 hw4Var, byte b) {
        this.a = b;
        this.b = hw4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hw4 hw4Var = this.b;
        switch (b) {
            case 0:
                hw4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw4Var.invalidate();
                return;
            case 1:
                hw4Var.getClass();
                hw4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                hw4Var.invalidate();
                return;
            default:
                hw4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw4Var.invalidate();
                return;
        }
    }
}
