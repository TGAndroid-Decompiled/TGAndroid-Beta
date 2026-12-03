package defpackage;

import android.animation.ValueAnimator;
public final class io8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lo8 b;

    public io8(lo8 lo8Var, byte b) {
        this.a = b;
        this.b = lo8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lo8 lo8Var = this.b;
        switch (b) {
            case 0:
                lo8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lo8Var.c(true);
                return;
            default:
                lo8Var.getClass();
                lo8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lo8Var.c(true);
                return;
        }
    }
}
