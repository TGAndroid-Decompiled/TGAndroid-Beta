package defpackage;

import android.animation.ValueAnimator;
public final class er8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hr8 b;

    public er8(hr8 hr8Var, byte b) {
        this.a = b;
        this.b = hr8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hr8 hr8Var = this.b;
        switch (b) {
            case 0:
                hr8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hr8Var.c(true);
                return;
            default:
                hr8Var.getClass();
                hr8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hr8Var.c(true);
                return;
        }
    }
}
