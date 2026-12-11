package defpackage;

import android.animation.ValueAnimator;
public final class rq4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tq4 b;

    public rq4(tq4 tq4Var, byte b) {
        this.a = b;
        this.b = tq4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tq4 tq4Var = this.b;
        switch (b) {
            case 0:
                tq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tq4Var.invalidate();
                return;
            case 1:
                tq4Var.getClass();
                tq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                tq4Var.invalidate();
                return;
            default:
                tq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tq4Var.invalidate();
                return;
        }
    }
}
