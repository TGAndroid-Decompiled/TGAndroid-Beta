package defpackage;

import android.animation.ValueAnimator;
public final class lq4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nq4 b;

    public lq4(nq4 nq4Var, byte b) {
        this.a = b;
        this.b = nq4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nq4 nq4Var = this.b;
        switch (b) {
            case 0:
                nq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nq4Var.invalidate();
                return;
            case 1:
                nq4Var.getClass();
                nq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                nq4Var.invalidate();
                return;
            default:
                nq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nq4Var.invalidate();
                return;
        }
    }
}
