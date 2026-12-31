package defpackage;

import android.animation.ValueAnimator;
public final class dt8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final it8 b;

    public dt8(it8 it8Var, byte b) {
        this.a = b;
        this.b = it8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        it8 it8Var = this.b;
        switch (b) {
            case 0:
                it8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                it8Var.invalidate();
                return;
            case 1:
                it8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = it8Var.M + pm.M(28.0f);
                float M2 = it8Var.N + pm.M(52.0f);
                float f = it8Var.H;
                it8Var.K = M - (M * f);
                it8Var.L = M2 - (f * M2);
                it8Var.invalidate();
                return;
            case 2:
                it8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (pm.q.x - pm.M(36.0f)) - pm.M(52.0f);
                gt8 gt8Var = it8Var.c;
                gt8Var.getLayoutParams().width = pm.M(52.0f) + ((int) (M3 * it8Var.I));
                gt8Var.requestLayout();
                return;
            default:
                it8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                it8Var.e();
                return;
        }
    }
}
