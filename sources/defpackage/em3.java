package defpackage;

import android.animation.ValueAnimator;
public final class em3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bp3 b;

    public em3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3Var.b5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                bp3Var.h5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                bp3Var.f5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
