package defpackage;

import android.animation.ValueAnimator;
public final class pi3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yi3 b;

    public pi3(yi3 yi3Var, byte b) {
        this.a = b;
        this.b = yi3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yi3 yi3Var = this.b;
        switch (b) {
            case 0:
                yi3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3Var.invalidate();
                return;
            case 1:
                yi3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3Var.invalidate();
                return;
            default:
                yi3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3Var.invalidate();
                return;
        }
    }
}
