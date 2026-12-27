package defpackage;

import android.animation.ValueAnimator;
public final class kx1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zu7 b;

    public kx1(zu7 zu7Var, byte b) {
        this.a = b;
        this.b = zu7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                zu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                zu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                zu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
