package defpackage;

import android.animation.ValueAnimator;
public final class pz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xz0 b;

    public pz0(xz0 xz0Var, byte b) {
        this.a = b;
        this.b = xz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xz0 xz0Var = this.b;
        switch (b) {
            case 0:
                xz0Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xz0Var.invalidate();
                return;
            case 1:
                xz0Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                xz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xz0Var.invalidate();
                return;
        }
    }
}
