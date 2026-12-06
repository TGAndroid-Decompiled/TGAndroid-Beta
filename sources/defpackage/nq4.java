package defpackage;

import android.animation.ValueAnimator;
public final class nq4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pq4 b;

    public nq4(pq4 pq4Var, byte b) {
        this.a = b;
        this.b = pq4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pq4 pq4Var = this.b;
        switch (b) {
            case 0:
                pq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pq4Var.invalidate();
                return;
            case 1:
                pq4Var.getClass();
                pq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                pq4Var.invalidate();
                return;
            default:
                pq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pq4Var.invalidate();
                return;
        }
    }
}
