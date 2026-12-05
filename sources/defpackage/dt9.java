package defpackage;

import android.animation.ValueAnimator;
public final class dt9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gt9 b;

    public dt9(gt9 gt9Var, byte b) {
        this.a = b;
        this.b = gt9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gt9 gt9Var = this.b;
        switch (b) {
            case 0:
                gt9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gt9Var.g();
                return;
            default:
                gt9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gt9Var.g();
                return;
        }
    }
}
