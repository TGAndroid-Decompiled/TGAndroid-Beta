package defpackage;

import android.animation.ValueAnimator;
public final class er9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hr9 b;

    public er9(hr9 hr9Var, byte b) {
        this.a = b;
        this.b = hr9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hr9 hr9Var = this.b;
        switch (b) {
            case 0:
                hr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hr9Var.g();
                return;
            default:
                hr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hr9Var.g();
                return;
        }
    }
}
