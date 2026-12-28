package defpackage;

import android.animation.ValueAnimator;
public final class mw8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rw8 b;

    public mw8(rw8 rw8Var, byte b) {
        this.a = b;
        this.b = rw8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rw8 rw8Var = this.b;
        switch (b) {
            case 0:
                rw8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rw8Var.invalidate();
                return;
            case 1:
                rw8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = rw8Var.M + nm.M(28.0f);
                float M2 = rw8Var.N + nm.M(52.0f);
                float f = rw8Var.H;
                rw8Var.K = M - (M * f);
                rw8Var.L = M2 - (f * M2);
                rw8Var.invalidate();
                return;
            case 2:
                rw8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (nm.q.x - nm.M(36.0f)) - nm.M(52.0f);
                pw8 pw8Var = rw8Var.c;
                pw8Var.getLayoutParams().width = nm.M(52.0f) + ((int) (M3 * rw8Var.I));
                pw8Var.requestLayout();
                return;
            default:
                rw8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rw8Var.e();
                return;
        }
    }
}
