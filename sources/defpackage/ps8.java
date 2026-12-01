package defpackage;

import android.animation.ValueAnimator;
public final class ps8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final us8 b;

    public ps8(us8 us8Var, byte b) {
        this.a = b;
        this.b = us8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        us8 us8Var = this.b;
        switch (b) {
            case 0:
                us8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                us8Var.invalidate();
                return;
            case 1:
                us8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = us8Var.J + gl.M(28.0f);
                float M2 = us8Var.K + gl.M(52.0f);
                float f = us8Var.E;
                us8Var.H = M - (M * f);
                us8Var.I = M2 - (f * M2);
                us8Var.invalidate();
                return;
            case 2:
                us8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                ss8 ss8Var = us8Var.c;
                ss8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M3 * us8Var.F));
                ss8Var.requestLayout();
                return;
            default:
                us8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                us8Var.e();
                return;
        }
    }
}
