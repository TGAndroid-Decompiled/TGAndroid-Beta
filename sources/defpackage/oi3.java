package defpackage;

import android.animation.ValueAnimator;
public final class oi3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xi3 b;

    public oi3(xi3 xi3Var, byte b) {
        this.a = b;
        this.b = xi3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xi3 xi3Var = this.b;
        switch (b) {
            case 0:
                xi3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3Var.invalidate();
                return;
            case 1:
                xi3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3Var.invalidate();
                return;
            default:
                xi3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3Var.invalidate();
                return;
        }
    }
}
