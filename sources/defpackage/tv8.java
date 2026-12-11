package defpackage;

import android.animation.ValueAnimator;
public final class tv8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yv8 b;

    public tv8(yv8 yv8Var, byte b) {
        this.a = b;
        this.b = yv8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv8 yv8Var = this.b;
        switch (b) {
            case 0:
                yv8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv8Var.invalidate();
                return;
            case 1:
                yv8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = yv8Var.J + am.M(28.0f);
                float M2 = yv8Var.K + am.M(52.0f);
                float f = yv8Var.E;
                yv8Var.H = M - (M * f);
                yv8Var.I = M2 - (f * M2);
                yv8Var.invalidate();
                return;
            case 2:
                yv8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (am.q.x - am.M(36.0f)) - am.M(52.0f);
                wv8 wv8Var = yv8Var.c;
                wv8Var.getLayoutParams().width = am.M(52.0f) + ((int) (M3 * yv8Var.F));
                wv8Var.requestLayout();
                return;
            default:
                yv8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv8Var.e();
                return;
        }
    }
}
