package defpackage;

import android.animation.ValueAnimator;
public final class fy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ry0 b;

    public fy0(ry0 ry0Var, byte b) {
        this.a = b;
        this.b = ry0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ry0 ry0Var = this.b;
        switch (b) {
            case 0:
                ry0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy0 iy0Var = ry0Var.c;
                if (iy0Var != null) {
                    iy0Var.invalidate();
                    return;
                }
                return;
            case 1:
                ry0Var.b0();
                return;
            case 2:
                ry0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy0 iy0Var2 = ry0Var.c;
                if (iy0Var2 != null) {
                    iy0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                ry0Var.b0();
                return;
            case 4:
                ry0Var.b0();
                return;
            case 5:
                ry0Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ry0Var.t0(ry0Var.X.intValue(), intValue, intValue);
                return;
        }
    }
}
