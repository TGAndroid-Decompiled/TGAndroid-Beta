package defpackage;

import android.animation.ValueAnimator;
public final class qm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zv1 b;

    public qm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Uc();
                return;
            case 1:
                zv1Var.cb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.O7();
                return;
            case 2:
                zv1Var.cb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.O7();
                return;
            case 3:
                zv1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Uc();
                return;
            default:
                zv1Var.b9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nu1 nu1Var = zv1Var.m1;
                if (nu1Var != null) {
                    nu1Var.invalidate();
                    zv1Var.A0.invalidate();
                    return;
                }
                return;
        }
    }
}
