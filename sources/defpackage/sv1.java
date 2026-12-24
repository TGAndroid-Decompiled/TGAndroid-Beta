package defpackage;

import android.animation.ValueAnimator;
public final class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cp7 b;

    public sv1(cp7 cp7Var, byte b) {
        this.a = b;
        this.b = cp7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cp7 cp7Var = this.b;
        switch (b) {
            case 0:
                cp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                cp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                cp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
