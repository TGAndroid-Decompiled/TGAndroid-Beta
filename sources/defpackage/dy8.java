package defpackage;

import android.animation.ValueAnimator;
public final class dy8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final iy8 b;

    public dy8(iy8 iy8Var, byte b) {
        this.a = b;
        this.b = iy8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iy8 iy8Var = this.b;
        switch (b) {
            case 0:
                iy8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy8Var.invalidate();
                return;
            case 1:
                iy8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = iy8Var.M + nm.M(28.0f);
                float M2 = iy8Var.N + nm.M(52.0f);
                float f = iy8Var.H;
                iy8Var.K = M - (M * f);
                iy8Var.L = M2 - (f * M2);
                iy8Var.invalidate();
                return;
            case 2:
                iy8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (nm.q.x - nm.M(36.0f)) - nm.M(52.0f);
                gy8 gy8Var = iy8Var.c;
                gy8Var.getLayoutParams().width = nm.M(52.0f) + ((int) (M3 * iy8Var.I));
                gy8Var.requestLayout();
                return;
            default:
                iy8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy8Var.e();
                return;
        }
    }
}
