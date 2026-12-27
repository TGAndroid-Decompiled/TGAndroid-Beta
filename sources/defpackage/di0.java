package defpackage;

import android.animation.ValueAnimator;
public final class di0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gi0 b;

    public di0(gi0 gi0Var, byte b) {
        this.a = b;
        this.b = gi0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gi0 gi0Var = this.b;
        switch (b) {
            case 0:
                gi0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0Var.L = true;
                gi0Var.invalidate();
                return;
            case 1:
                gi0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0Var.L = true;
                gi0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0Var.z0 = floatValue;
                gi0Var.x0.setAlpha(floatValue);
                gi0Var.invalidate();
                return;
        }
    }
}
