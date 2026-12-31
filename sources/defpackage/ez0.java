package defpackage;

import android.animation.ValueAnimator;
public final class ez0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mz0 b;

    public ez0(mz0 mz0Var, byte b) {
        this.a = b;
        this.b = mz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mz0 mz0Var = this.b;
        switch (b) {
            case 0:
                mz0Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz0Var.invalidate();
                return;
            case 1:
                mz0Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                mz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz0Var.invalidate();
                return;
        }
    }
}
