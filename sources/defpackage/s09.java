package defpackage;

import android.animation.ValueAnimator;
public final class s09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u09 b;

    public s09(u09 u09Var, byte b) {
        this.a = b;
        this.b = u09Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u09 u09Var = this.b;
        switch (b) {
            case 0:
                u09Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3 xg3Var = u09Var.H;
                if (xg3Var != null) {
                    xg3Var.invalidate();
                    return;
                }
                return;
            case 1:
                u09Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3 xg3Var2 = u09Var.H;
                if (xg3Var2 != null) {
                    xg3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                u09Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3 xg3Var3 = u09Var.H;
                if (xg3Var3 != null) {
                    xg3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                u09Var.getClass();
                u09Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                xg3 xg3Var4 = u09Var.H;
                if (xg3Var4 != null) {
                    xg3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                u09Var.getClass();
                u09Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u09Var.F = true;
                xg3 xg3Var5 = u09Var.H;
                if (xg3Var5 != null) {
                    xg3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                u09Var.getClass();
                u09Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u09Var.F = false;
                xg3 xg3Var6 = u09Var.H;
                if (xg3Var6 != null) {
                    xg3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                u09Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3 xg3Var7 = u09Var.H;
                if (xg3Var7 != null) {
                    xg3Var7.invalidate();
                }
                sm0 sm0Var = u09Var.I;
                if (sm0Var != null) {
                    sm0Var.invalidate();
                    return;
                }
                return;
            default:
                u09Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3 xg3Var8 = u09Var.H;
                if (xg3Var8 != null) {
                    xg3Var8.invalidate();
                }
                sm0 sm0Var2 = u09Var.I;
                if (sm0Var2 != null) {
                    sm0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
