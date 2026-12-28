package defpackage;

import android.animation.ValueAnimator;
public final class cs4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final es4 b;

    public cs4(es4 es4Var, byte b) {
        this.a = b;
        this.b = es4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        es4 es4Var = this.b;
        switch (b) {
            case 0:
                es4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es4Var.invalidate();
                return;
            case 1:
                es4Var.getClass();
                es4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                es4Var.invalidate();
                return;
            default:
                es4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es4Var.invalidate();
                return;
        }
    }
}
