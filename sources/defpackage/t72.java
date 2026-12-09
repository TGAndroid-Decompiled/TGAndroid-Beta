package defpackage;

import android.animation.ValueAnimator;
public final class t72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x72 b;

    public t72(x72 x72Var, byte b) {
        this.a = b;
        this.b = x72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x72 x72Var = this.b;
        switch (b) {
            case 0:
                x72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x72Var.invalidate();
                return;
            default:
                x72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x72Var.invalidate();
                return;
        }
    }
}
