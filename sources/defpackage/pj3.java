package defpackage;

import android.animation.ValueAnimator;
public final class pj3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nm3 b;

    public pj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.U4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                nm3Var.a5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                nm3Var.Y4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
