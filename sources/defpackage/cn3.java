package defpackage;

import android.animation.ValueAnimator;
public final class cn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zp3 b;

    public cn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.b5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                zp3Var.h5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                zp3Var.f5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
