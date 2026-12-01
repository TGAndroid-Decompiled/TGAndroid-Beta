package defpackage;

import android.animation.ValueAnimator;
public final class jp4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lp4 b;

    public jp4(lp4 lp4Var, byte b) {
        this.a = b;
        this.b = lp4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lp4 lp4Var = this.b;
        switch (b) {
            case 0:
                lp4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lp4Var.invalidate();
                return;
            case 1:
                lp4Var.getClass();
                lp4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                lp4Var.invalidate();
                return;
            default:
                lp4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lp4Var.invalidate();
                return;
        }
    }
}
