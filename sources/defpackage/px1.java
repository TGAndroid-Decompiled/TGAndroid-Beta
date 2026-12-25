package defpackage;

import android.animation.ValueAnimator;
public final class px1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pu7 b;

    public px1(pu7 pu7Var, byte b) {
        this.a = b;
        this.b = pu7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pu7 pu7Var = this.b;
        switch (b) {
            case 0:
                pu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                pu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                pu7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
