package defpackage;

import android.animation.ValueAnimator;
public final class uq8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xq8 b;

    public uq8(xq8 xq8Var, byte b) {
        this.a = b;
        this.b = xq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xq8 xq8Var = this.b;
        switch (b) {
            case 0:
                xq8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq8Var.c(true);
                return;
            default:
                xq8Var.getClass();
                xq8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq8Var.c(true);
                return;
        }
    }
}
