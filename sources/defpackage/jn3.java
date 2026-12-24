package defpackage;

import android.animation.ValueAnimator;
public final class jn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gq3 b;

    public jn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                gq3Var.b5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                gq3Var.h5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                gq3Var.f5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
