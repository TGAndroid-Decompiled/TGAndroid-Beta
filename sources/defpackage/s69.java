package defpackage;

import android.animation.ValueAnimator;
public final class s69 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u69 b;

    public s69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                u69Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var = u69Var.H;
                if (xi3Var != null) {
                    xi3Var.invalidate();
                    return;
                }
                return;
            case 1:
                u69Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var2 = u69Var.H;
                if (xi3Var2 != null) {
                    xi3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                u69Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var3 = u69Var.H;
                if (xi3Var3 != null) {
                    xi3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                u69Var.getClass();
                u69Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                xi3 xi3Var4 = u69Var.H;
                if (xi3Var4 != null) {
                    xi3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                u69Var.getClass();
                u69Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u69Var.F = true;
                xi3 xi3Var5 = u69Var.H;
                if (xi3Var5 != null) {
                    xi3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                u69Var.getClass();
                u69Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u69Var.F = false;
                xi3 xi3Var6 = u69Var.H;
                if (xi3Var6 != null) {
                    xi3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                u69Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var7 = u69Var.H;
                if (xi3Var7 != null) {
                    xi3Var7.invalidate();
                }
                sn0 sn0Var = u69Var.I;
                if (sn0Var != null) {
                    sn0Var.invalidate();
                    return;
                }
                return;
            default:
                u69Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3 xi3Var8 = u69Var.H;
                if (xi3Var8 != null) {
                    xi3Var8.invalidate();
                }
                sn0 sn0Var2 = u69Var.I;
                if (sn0Var2 != null) {
                    sn0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
