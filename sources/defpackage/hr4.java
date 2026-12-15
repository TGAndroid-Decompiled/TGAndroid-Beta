package defpackage;

import android.animation.ValueAnimator;
public final class hr4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jr4 b;

    public hr4(jr4 jr4Var, byte b) {
        this.a = b;
        this.b = jr4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jr4 jr4Var = this.b;
        switch (b) {
            case 0:
                jr4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jr4Var.invalidate();
                return;
            case 1:
                jr4Var.getClass();
                jr4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jr4Var.invalidate();
                return;
            default:
                jr4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jr4Var.invalidate();
                return;
        }
    }
}
