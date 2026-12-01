package defpackage;

import android.animation.ValueAnimator;
public final class un8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xn8 b;

    public un8(xn8 xn8Var, byte b) {
        this.a = b;
        this.b = xn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xn8 xn8Var = this.b;
        switch (b) {
            case 0:
                xn8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn8Var.c(true);
                return;
            default:
                xn8Var.getClass();
                xn8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn8Var.c(true);
                return;
        }
    }
}
