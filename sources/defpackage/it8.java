package defpackage;

import android.animation.ValueAnimator;
public final class it8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nt8 b;

    public it8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                nt8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nt8Var.invalidate();
                return;
            case 1:
                nt8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = nt8Var.J + pl.M(28.0f);
                float M2 = nt8Var.K + pl.M(52.0f);
                float f = nt8Var.E;
                nt8Var.H = M - (M * f);
                nt8Var.I = M2 - (f * M2);
                nt8Var.invalidate();
                return;
            case 2:
                nt8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (pl.q.x - pl.M(36.0f)) - pl.M(52.0f);
                lt8 lt8Var = nt8Var.c;
                lt8Var.getLayoutParams().width = pl.M(52.0f) + ((int) (M3 * nt8Var.F));
                lt8Var.requestLayout();
                return;
            default:
                nt8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nt8Var.e();
                return;
        }
    }
}
