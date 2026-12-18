package defpackage;

import android.animation.ValueAnimator;
public final class t82 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x82 b;

    public t82(x82 x82Var, byte b) {
        this.a = b;
        this.b = x82Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x82 x82Var = this.b;
        switch (b) {
            case 0:
                x82Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x82Var.invalidate();
                return;
            default:
                x82Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x82Var.invalidate();
                return;
        }
    }
}
