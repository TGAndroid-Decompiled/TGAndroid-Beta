package defpackage;

import android.animation.ValueAnimator;
public final class qf3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ag3 b;

    public qf3(ag3 ag3Var, byte b) {
        this.a = b;
        this.b = ag3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ag3 ag3Var = this.b;
        switch (b) {
            case 0:
                ag3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3Var.invalidate();
                return;
            case 1:
                ag3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3Var.invalidate();
                return;
            default:
                ag3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3Var.invalidate();
                return;
        }
    }
}
