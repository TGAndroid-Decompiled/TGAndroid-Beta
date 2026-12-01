package defpackage;

import android.animation.ValueAnimator;
public final class ss8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xs8 b;

    public ss8(xs8 xs8Var, byte b) {
        this.a = b;
        this.b = xs8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xs8 xs8Var = this.b;
        switch (b) {
            case 0:
                xs8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xs8Var.invalidate();
                return;
            case 1:
                xs8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = xs8Var.J + gl.M(28.0f);
                float M2 = xs8Var.K + gl.M(52.0f);
                float f = xs8Var.E;
                xs8Var.H = M - (M * f);
                xs8Var.I = M2 - (f * M2);
                xs8Var.invalidate();
                return;
            case 2:
                xs8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                vs8 vs8Var = xs8Var.c;
                vs8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M3 * xs8Var.F));
                vs8Var.requestLayout();
                return;
            default:
                xs8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xs8Var.e();
                return;
        }
    }
}
