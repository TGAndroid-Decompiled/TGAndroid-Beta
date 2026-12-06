package defpackage;

import android.animation.ValueAnimator;
public final class ey0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qy0 b;

    public ey0(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                qy0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0 hy0Var = qy0Var.c;
                if (hy0Var != null) {
                    hy0Var.invalidate();
                    return;
                }
                return;
            case 1:
                qy0Var.b0();
                return;
            case 2:
                qy0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0 hy0Var2 = qy0Var.c;
                if (hy0Var2 != null) {
                    hy0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                qy0Var.b0();
                return;
            case 4:
                qy0Var.b0();
                return;
            case 5:
                qy0Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qy0Var.s0(qy0Var.X.intValue(), intValue, intValue);
                return;
        }
    }
}
