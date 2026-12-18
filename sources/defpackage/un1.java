package defpackage;

import android.animation.ValueAnimator;
public final class un1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zw1 b;

    public un1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.A3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.bd();
                return;
            case 1:
                zw1Var.kb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.R7();
                return;
            case 2:
                zw1Var.kb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.R7();
                return;
            case 3:
                zw1Var.A3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.bd();
                return;
            default:
                zw1Var.g9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nv1 nv1Var = zw1Var.p1;
                if (nv1Var != null) {
                    nv1Var.invalidate();
                    zw1Var.D0.invalidate();
                    return;
                }
                return;
        }
    }
}
