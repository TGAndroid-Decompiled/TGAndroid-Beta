package defpackage;

import android.animation.ValueAnimator;
public final class lq8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pq8 b;

    public lq8(pq8 pq8Var, byte b) {
        this.a = b;
        this.b = pq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pq8 pq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pq8Var.E2.getLayoutParams().height = ol.V1(floatValue, pq8Var.F2[0].getHeight(), pq8Var.F2[1].getHeight());
                pq8Var.E2.requestLayout();
                return;
            default:
                pq8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pq8Var.c.invalidate();
                return;
        }
    }
}
