package defpackage;

import android.animation.ValueAnimator;
public final class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bp7 b;

    public sv1(bp7 bp7Var, byte b) {
        this.a = b;
        this.b = bp7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bp7 bp7Var = this.b;
        switch (b) {
            case 0:
                bp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                bp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                bp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
