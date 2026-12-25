package defpackage;

import android.animation.ValueAnimator;
public final class f49 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l49 b;

    public f49(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                l49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l49Var.invalidate();
                return;
            case 1:
                l49Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = l49Var.M + cn.M(28.0f);
                float M2 = l49Var.N + cn.M(52.0f);
                float f = l49Var.H;
                l49Var.K = M - (M * f);
                l49Var.L = M2 - (f * M2);
                l49Var.invalidate();
                return;
            case 2:
                l49Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (cn.q.x - cn.M(36.0f)) - cn.M(52.0f);
                i49 i49Var = l49Var.c;
                i49Var.getLayoutParams().width = cn.M(52.0f) + ((int) (M3 * l49Var.I));
                i49Var.requestLayout();
                return;
            default:
                l49Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l49Var.e();
                return;
        }
    }
}
