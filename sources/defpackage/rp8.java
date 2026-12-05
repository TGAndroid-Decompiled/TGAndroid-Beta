package defpackage;

import android.animation.ValueAnimator;
public final class rp8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final up8 b;

    public rp8(up8 up8Var, byte b) {
        this.a = b;
        this.b = up8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        up8 up8Var = this.b;
        switch (b) {
            case 0:
                up8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.c(true);
                return;
            default:
                up8Var.getClass();
                up8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.c(true);
                return;
        }
    }
}
