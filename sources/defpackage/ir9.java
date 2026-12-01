package defpackage;

import android.animation.ValueAnimator;
public final class ir9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lr9 b;

    public ir9(lr9 lr9Var, byte b) {
        this.a = b;
        this.b = lr9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lr9 lr9Var = this.b;
        switch (b) {
            case 0:
                lr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lr9Var.g();
                return;
            default:
                lr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lr9Var.g();
                return;
        }
    }
}
