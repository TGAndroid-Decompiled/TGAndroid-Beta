package defpackage;

import android.animation.ValueAnimator;
public final class q72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u72 b;

    public q72(u72 u72Var, byte b) {
        this.a = b;
        this.b = u72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u72 u72Var = this.b;
        switch (b) {
            case 0:
                u72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u72Var.invalidate();
                return;
            default:
                u72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u72Var.invalidate();
                return;
        }
    }
}
