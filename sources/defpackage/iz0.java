package defpackage;

import android.animation.ValueAnimator;
public final class iz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pz0 b;

    public iz0(pz0 pz0Var, byte b) {
        this.a = b;
        this.b = pz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pz0 pz0Var = this.b;
        switch (b) {
            case 0:
                pz0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pz0Var.invalidate();
                return;
            case 1:
                pz0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                pz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pz0Var.invalidate();
                return;
        }
    }
}
