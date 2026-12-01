package defpackage;

import android.animation.ValueAnimator;
public final class qn8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tn8 b;

    public qn8(tn8 tn8Var, byte b) {
        this.a = b;
        this.b = tn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tn8 tn8Var = this.b;
        switch (b) {
            case 0:
                tn8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn8Var.c(true);
                return;
            default:
                tn8Var.getClass();
                tn8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn8Var.c(true);
                return;
        }
    }
}
