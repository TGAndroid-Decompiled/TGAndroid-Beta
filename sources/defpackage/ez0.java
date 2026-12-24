package defpackage;

import android.animation.ValueAnimator;
public final class ez0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lz0 b;

    public ez0(lz0 lz0Var, byte b) {
        this.a = b;
        this.b = lz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lz0 lz0Var = this.b;
        switch (b) {
            case 0:
                lz0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lz0Var.invalidate();
                return;
            case 1:
                lz0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                lz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lz0Var.invalidate();
                return;
        }
    }
}
