package defpackage;

import android.animation.ValueAnimator;
public final class uv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yl7 b;

    public uv1(yl7 yl7Var, byte b) {
        this.a = b;
        this.b = yl7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yl7 yl7Var = this.b;
        switch (b) {
            case 0:
                yl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                yl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                yl7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
