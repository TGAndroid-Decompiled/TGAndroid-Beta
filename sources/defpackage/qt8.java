package defpackage;

import android.animation.ValueAnimator;
public final class qt8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tt8 b;

    public qt8(tt8 tt8Var, byte b) {
        this.a = b;
        this.b = tt8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tt8 tt8Var = this.b;
        switch (b) {
            case 0:
                tt8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tt8Var.c(true);
                return;
            default:
                tt8Var.getClass();
                tt8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tt8Var.c(true);
                return;
        }
    }
}
