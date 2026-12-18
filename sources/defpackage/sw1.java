package defpackage;

import android.animation.ValueAnimator;
public final class sw1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rt7 b;

    public sw1(rt7 rt7Var, byte b) {
        this.a = b;
        this.b = rt7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rt7 rt7Var = this.b;
        switch (b) {
            case 0:
                rt7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                rt7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                rt7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
