package defpackage;

import android.animation.ValueAnimator;
public final class l89 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n89 b;

    public l89(n89 n89Var, byte b) {
        this.a = b;
        this.b = n89Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n89 n89Var = this.b;
        switch (b) {
            case 0:
                n89Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var = n89Var.H;
                if (yi3Var != null) {
                    yi3Var.invalidate();
                    return;
                }
                return;
            case 1:
                n89Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var2 = n89Var.H;
                if (yi3Var2 != null) {
                    yi3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                n89Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var3 = n89Var.H;
                if (yi3Var3 != null) {
                    yi3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                n89Var.getClass();
                n89Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                yi3 yi3Var4 = n89Var.H;
                if (yi3Var4 != null) {
                    yi3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                n89Var.getClass();
                n89Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n89Var.F = true;
                yi3 yi3Var5 = n89Var.H;
                if (yi3Var5 != null) {
                    yi3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                n89Var.getClass();
                n89Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n89Var.F = false;
                yi3 yi3Var6 = n89Var.H;
                if (yi3Var6 != null) {
                    yi3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                n89Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var7 = n89Var.H;
                if (yi3Var7 != null) {
                    yi3Var7.invalidate();
                }
                sn0 sn0Var = n89Var.I;
                if (sn0Var != null) {
                    sn0Var.invalidate();
                    return;
                }
                return;
            default:
                n89Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi3 yi3Var8 = n89Var.H;
                if (yi3Var8 != null) {
                    yi3Var8.invalidate();
                }
                sn0 sn0Var2 = n89Var.I;
                if (sn0Var2 != null) {
                    sn0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
