package defpackage;

import android.animation.ValueAnimator;
public final class hv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tk7 b;

    public hv1(tk7 tk7Var, byte b) {
        this.a = b;
        this.b = tk7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tk7 tk7Var = this.b;
        switch (b) {
            case 0:
                tk7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                tk7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                tk7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
