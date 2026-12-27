package defpackage;

import android.animation.ValueAnimator;
public final class mo1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rx1 b;

    public mo1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.md();
                return;
            case 1:
                rx1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.W7();
                return;
            case 2:
                rx1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.W7();
                return;
            case 3:
                rx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.md();
                return;
            default:
                rx1Var.j9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ew1 ew1Var = rx1Var.q1;
                if (ew1Var != null) {
                    ew1Var.invalidate();
                    rx1Var.E0.invalidate();
                    return;
                }
                return;
        }
    }
}
