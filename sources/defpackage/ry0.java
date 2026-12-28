package defpackage;

import android.animation.ValueAnimator;
public final class ry0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dz0 b;

    public ry0(dz0 dz0Var, byte b) {
        this.a = b;
        this.b = dz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                dz0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy0 uy0Var = dz0Var.c;
                if (uy0Var != null) {
                    uy0Var.invalidate();
                    return;
                }
                return;
            case 1:
                dz0Var.c0();
                return;
            case 2:
                dz0Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy0 uy0Var2 = dz0Var.c;
                if (uy0Var2 != null) {
                    uy0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                dz0Var.c0();
                return;
            case 4:
                dz0Var.c0();
                return;
            case 5:
                dz0Var.c0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dz0Var.t0(dz0Var.a0.intValue(), intValue, intValue);
                return;
        }
    }
}
