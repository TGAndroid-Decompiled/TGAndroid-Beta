package defpackage;

import android.animation.ValueAnimator;
public final class uv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ml7 b;

    public uv1(ml7 ml7Var, byte b) {
        this.a = b;
        this.b = ml7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ml7 ml7Var = this.b;
        switch (b) {
            case 0:
                ml7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ml7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ml7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
