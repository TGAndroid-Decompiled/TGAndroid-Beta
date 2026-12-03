package defpackage;

import android.animation.ValueAnimator;
public final class ti3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sl3 b;

    public ti3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.T4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                sl3Var.Z4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                sl3Var.X4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
