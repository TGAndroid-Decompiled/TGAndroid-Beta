package defpackage;

import android.animation.ValueAnimator;
public final class an1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hw1 b;

    public an1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.Wc();
                return;
            case 1:
                hw1Var.hb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.O7();
                return;
            case 2:
                hw1Var.hb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.O7();
                return;
            case 3:
                hw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw1Var.Wc();
                return;
            default:
                hw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vu1 vu1Var = hw1Var.m1;
                if (vu1Var != null) {
                    vu1Var.invalidate();
                    hw1Var.A0.invalidate();
                    return;
                }
                return;
        }
    }
}
