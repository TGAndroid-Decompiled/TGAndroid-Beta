package defpackage;

import android.animation.ValueAnimator;
public final class ay0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hy0 b;

    public ay0(hy0 hy0Var, byte b) {
        this.a = b;
        this.b = hy0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                hy0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0Var.invalidate();
                return;
            case 1:
                hy0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                hy0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0Var.invalidate();
                return;
        }
    }
}
