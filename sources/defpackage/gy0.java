package defpackage;

import android.animation.ValueAnimator;
public final class gy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sy0 b;

    public gy0(sy0 sy0Var, byte b) {
        this.a = b;
        this.b = sy0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                sy0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jy0 jy0Var = sy0Var.c;
                if (jy0Var != null) {
                    jy0Var.invalidate();
                    return;
                }
                return;
            case 1:
                sy0Var.b0();
                return;
            case 2:
                sy0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jy0 jy0Var2 = sy0Var.c;
                if (jy0Var2 != null) {
                    jy0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                sy0Var.b0();
                return;
            case 4:
                sy0Var.b0();
                return;
            case 5:
                sy0Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sy0Var.s0(sy0Var.a0.intValue(), intValue, intValue);
                return;
        }
    }
}
