package defpackage;

import android.animation.ValueAnimator;
public final class nq7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lr7 b;

    public nq7(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lr7Var.Z1();
                return;
            default:
                lr7Var.k1();
                return;
        }
    }
}
