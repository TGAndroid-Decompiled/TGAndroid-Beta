package defpackage;

import android.animation.ValueAnimator;
public final class a09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d09 b;

    public a09(d09 d09Var, byte b) {
        this.a = b;
        this.b = d09Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d09 d09Var = this.b;
        switch (b) {
            case 0:
                d09Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d09Var.c(true);
                return;
            default:
                d09Var.getClass();
                d09Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d09Var.c(true);
                return;
        }
    }
}
