package defpackage;

import android.animation.ValueAnimator;
public final class sw8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xw8 b;

    public sw8(xw8 xw8Var, byte b) {
        this.a = b;
        this.b = xw8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xw8 xw8Var = this.b;
        switch (b) {
            case 0:
                xw8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xw8Var.invalidate();
                return;
            case 1:
                xw8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = xw8Var.J + bm.M(28.0f);
                float M2 = xw8Var.K + bm.M(52.0f);
                float f = xw8Var.E;
                xw8Var.H = M - (M * f);
                xw8Var.I = M2 - (f * M2);
                xw8Var.invalidate();
                return;
            case 2:
                xw8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                vw8 vw8Var = xw8Var.c;
                vw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M3 * xw8Var.F));
                vw8Var.requestLayout();
                return;
            default:
                xw8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xw8Var.e();
                return;
        }
    }
}
