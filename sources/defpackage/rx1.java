package defpackage;

import android.animation.ValueAnimator;
public final class rx1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dv7 b;

    public rx1(dv7 dv7Var, byte b) {
        this.a = b;
        this.b = dv7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dv7 dv7Var = this.b;
        switch (b) {
            case 0:
                dv7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                dv7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                dv7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
