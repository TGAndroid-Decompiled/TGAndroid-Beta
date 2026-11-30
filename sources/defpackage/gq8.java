package defpackage;

import android.animation.ValueAnimator;
public final class gq8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lq8 b;

    public gq8(lq8 lq8Var, byte b) {
        this.a = b;
        this.b = lq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lq8 lq8Var = this.b;
        switch (b) {
            case 0:
                lq8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lq8Var.invalidate();
                return;
            case 1:
                lq8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = lq8Var.J + gl.M(28.0f);
                float M2 = lq8Var.K + gl.M(52.0f);
                float f = lq8Var.E;
                lq8Var.H = M - (M * f);
                lq8Var.I = M2 - (f * M2);
                lq8Var.invalidate();
                return;
            case 2:
                lq8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                jq8 jq8Var = lq8Var.c;
                jq8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M3 * lq8Var.F));
                jq8Var.requestLayout();
                return;
            default:
                lq8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lq8Var.e();
                return;
        }
    }
}
