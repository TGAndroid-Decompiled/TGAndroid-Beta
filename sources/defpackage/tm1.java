package defpackage;

import android.animation.ValueAnimator;
public final class tm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cw1 b;

    public tm1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.Tc();
                return;
            case 1:
                cw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.N7();
                return;
            case 2:
                cw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.N7();
                return;
            case 3:
                cw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.Tc();
                return;
            default:
                cw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qu1 qu1Var = cw1Var.m1;
                if (qu1Var != null) {
                    qu1Var.invalidate();
                    cw1Var.A0.invalidate();
                    return;
                }
                return;
        }
    }
}
