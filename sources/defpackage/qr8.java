package defpackage;

import android.animation.ValueAnimator;
public final class qr8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tr8 b;

    public qr8(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
                tr8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tr8Var.c(true);
                return;
            default:
                tr8Var.getClass();
                tr8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tr8Var.c(true);
                return;
        }
    }
}
