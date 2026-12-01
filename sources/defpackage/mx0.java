package defpackage;

import android.animation.ValueAnimator;
public final class mx0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yx0 b;

    public mx0(yx0 yx0Var, byte b) {
        this.a = b;
        this.b = yx0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yx0 yx0Var = this.b;
        switch (b) {
            case 0:
                yx0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                px0 px0Var = yx0Var.c;
                if (px0Var != null) {
                    px0Var.invalidate();
                    return;
                }
                return;
            case 1:
                yx0Var.b0();
                return;
            case 2:
                yx0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                px0 px0Var2 = yx0Var.c;
                if (px0Var2 != null) {
                    px0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                yx0Var.b0();
                return;
            case 4:
                yx0Var.b0();
                return;
            case 5:
                yx0Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                yx0Var.s0(yx0Var.X.intValue(), intValue, intValue);
                return;
        }
    }
}
