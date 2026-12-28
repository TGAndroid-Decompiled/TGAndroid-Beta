package defpackage;

import android.animation.ValueAnimator;
public final class j72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n72 b;

    public j72(n72 n72Var, byte b) {
        this.a = b;
        this.b = n72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n72 n72Var = this.b;
        switch (b) {
            case 0:
                n72Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n72Var.invalidate();
                return;
            default:
                n72Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n72Var.invalidate();
                return;
        }
    }
}
