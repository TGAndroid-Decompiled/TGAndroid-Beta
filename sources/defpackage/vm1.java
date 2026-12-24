package defpackage;

import android.animation.ValueAnimator;
public final class vm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zv1 b;

    public vm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Yc();
                return;
            case 1:
                zv1Var.ib = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.L7();
                return;
            case 2:
                zv1Var.ib = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.L7();
                return;
            case 3:
                zv1Var.y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Yc();
                return;
            default:
                zv1Var.e9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nu1 nu1Var = zv1Var.n1;
                if (nu1Var != null) {
                    nu1Var.invalidate();
                    zv1Var.B0.invalidate();
                    return;
                }
                return;
        }
    }
}
