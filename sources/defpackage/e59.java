package defpackage;

import android.animation.ValueAnimator;
public final class e59 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k59 b;

    public e59(k59 k59Var, byte b) {
        this.a = b;
        this.b = k59Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                k59Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k59Var.invalidate();
                return;
            case 1:
                k59Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = k59Var.M + cn.M(28.0f);
                float M2 = k59Var.N + cn.M(52.0f);
                float f = k59Var.H;
                k59Var.K = M - (M * f);
                k59Var.L = M2 - (f * M2);
                k59Var.invalidate();
                return;
            case 2:
                k59Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (cn.q.x - cn.M(36.0f)) - cn.M(52.0f);
                h59 h59Var = k59Var.c;
                h59Var.getLayoutParams().width = cn.M(52.0f) + ((int) (M3 * k59Var.I));
                h59Var.requestLayout();
                return;
            default:
                k59Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k59Var.e();
                return;
        }
    }
}
