package defpackage;

import android.animation.ValueAnimator;
public final class fk3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final an3 b;

    public fk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.b5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                an3Var.h5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                an3Var.f5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
