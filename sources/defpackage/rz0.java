package defpackage;

import android.animation.ValueAnimator;
public final class rz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d01 b;

    public rz0(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                d01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uz0 uz0Var = d01Var.c;
                if (uz0Var != null) {
                    uz0Var.invalidate();
                    return;
                }
                return;
            case 1:
                d01Var.b0();
                return;
            case 2:
                d01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uz0 uz0Var2 = d01Var.c;
                if (uz0Var2 != null) {
                    uz0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                d01Var.b0();
                return;
            case 4:
                d01Var.b0();
                return;
            case 5:
                d01Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                d01Var.t0(d01Var.a0.intValue(), intValue, intValue);
                return;
        }
    }
}
