package defpackage;

import android.animation.ValueAnimator;
public final class si3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rl3 b;

    public si3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3Var.T4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                rl3Var.Z4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                rl3Var.X4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
