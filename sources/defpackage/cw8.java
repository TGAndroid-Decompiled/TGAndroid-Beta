package defpackage;

import android.animation.ValueAnimator;
public final class cw8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hw8 b;

    public cw8(hw8 hw8Var, byte b) {
        this.a = b;
        this.b = hw8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hw8 hw8Var = this.b;
        switch (b) {
            case 0:
                hw8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw8Var.invalidate();
                return;
            case 1:
                hw8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = hw8Var.J + bm.M(28.0f);
                float M2 = hw8Var.K + bm.M(52.0f);
                float f = hw8Var.E;
                hw8Var.H = M - (M * f);
                hw8Var.I = M2 - (f * M2);
                hw8Var.invalidate();
                return;
            case 2:
                hw8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                fw8 fw8Var = hw8Var.c;
                fw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M3 * hw8Var.F));
                fw8Var.requestLayout();
                return;
            default:
                hw8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw8Var.e();
                return;
        }
    }
}
