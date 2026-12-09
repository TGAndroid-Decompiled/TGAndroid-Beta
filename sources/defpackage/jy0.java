package defpackage;

import android.animation.ValueAnimator;
public final class jy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vy0 b;

    public jy0(vy0 vy0Var, byte b) {
        this.a = b;
        this.b = vy0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                vy0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                my0 my0Var = vy0Var.c;
                if (my0Var != null) {
                    my0Var.invalidate();
                    return;
                }
                return;
            case 1:
                vy0Var.b0();
                return;
            case 2:
                vy0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                my0 my0Var2 = vy0Var.c;
                if (my0Var2 != null) {
                    my0Var2.invalidate();
                    return;
                }
                return;
            case 3:
                vy0Var.b0();
                return;
            case 4:
                vy0Var.b0();
                return;
            case 5:
                vy0Var.b0();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vy0Var.s0(vy0Var.X.intValue(), intValue, intValue);
                return;
        }
    }
}
