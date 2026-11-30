package defpackage;

import android.animation.ValueAnimator;
public final class sl1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cv1 b;

    public sl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Sc();
                return;
            case 1:
                cv1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.M7();
                return;
            case 2:
                cv1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.M7();
                return;
            case 3:
                cv1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Sc();
                return;
            default:
                cv1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qt1 qt1Var = cv1Var.m1;
                if (qt1Var != null) {
                    qt1Var.invalidate();
                    cv1Var.A0.invalidate();
                    return;
                }
                return;
        }
    }
}
