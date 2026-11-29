package defpackage;

import android.animation.ValueAnimator;
public final class di3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bl3 b;

    public di3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3Var.T4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                bl3Var.Z4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                bl3Var.X4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
