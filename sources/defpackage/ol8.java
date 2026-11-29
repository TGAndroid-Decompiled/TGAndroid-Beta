package defpackage;

import android.animation.ValueAnimator;
public final class ol8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rl8 b;

    public ol8(rl8 rl8Var, byte b) {
        this.a = b;
        this.b = rl8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl8 rl8Var = this.b;
        switch (b) {
            case 0:
                rl8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl8Var.c(true);
                return;
            default:
                rl8Var.getClass();
                rl8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl8Var.c(true);
                return;
        }
    }
}
