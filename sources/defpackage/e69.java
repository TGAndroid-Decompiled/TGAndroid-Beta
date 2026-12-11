package defpackage;

import android.animation.ValueAnimator;
public final class e69 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g69 b;

    public e69(g69 g69Var, byte b) {
        this.a = b;
        this.b = g69Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g69 g69Var = this.b;
        switch (b) {
            case 0:
                g69Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3 xh3Var = g69Var.H;
                if (xh3Var != null) {
                    xh3Var.invalidate();
                    return;
                }
                return;
            case 1:
                g69Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3 xh3Var2 = g69Var.H;
                if (xh3Var2 != null) {
                    xh3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                g69Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3 xh3Var3 = g69Var.H;
                if (xh3Var3 != null) {
                    xh3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                g69Var.getClass();
                g69Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                xh3 xh3Var4 = g69Var.H;
                if (xh3Var4 != null) {
                    xh3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                g69Var.getClass();
                g69Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g69Var.F = true;
                xh3 xh3Var5 = g69Var.H;
                if (xh3Var5 != null) {
                    xh3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                g69Var.getClass();
                g69Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g69Var.F = false;
                xh3 xh3Var6 = g69Var.H;
                if (xh3Var6 != null) {
                    xh3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                g69Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3 xh3Var7 = g69Var.H;
                if (xh3Var7 != null) {
                    xh3Var7.invalidate();
                }
                bn0 bn0Var = g69Var.I;
                if (bn0Var != null) {
                    bn0Var.invalidate();
                    return;
                }
                return;
            default:
                g69Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3 xh3Var8 = g69Var.H;
                if (xh3Var8 != null) {
                    xh3Var8.invalidate();
                }
                bn0 bn0Var2 = g69Var.I;
                if (bn0Var2 != null) {
                    bn0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
