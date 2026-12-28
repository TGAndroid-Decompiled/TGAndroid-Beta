package defpackage;

import android.animation.ValueAnimator;
public final class bn1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yv1 b;

    public bn1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.md();
                return;
            case 1:
                yv1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.W7();
                return;
            case 2:
                yv1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.W7();
                return;
            case 3:
                yv1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.md();
                return;
            default:
                yv1Var.j9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pu1 pu1Var = yv1Var.q1;
                if (pu1Var != null) {
                    pu1Var.invalidate();
                    yv1Var.E0.invalidate();
                    return;
                }
                return;
        }
    }
}
