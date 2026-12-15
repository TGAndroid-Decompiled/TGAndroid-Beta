package defpackage;

import android.animation.ValueAnimator;
public final class i79 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k79 b;

    public i79(k79 k79Var, byte b) {
        this.a = b;
        this.b = k79Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k79 k79Var = this.b;
        switch (b) {
            case 0:
                k79Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var = k79Var.H;
                if (ki3Var != null) {
                    ki3Var.invalidate();
                    return;
                }
                return;
            case 1:
                k79Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var2 = k79Var.H;
                if (ki3Var2 != null) {
                    ki3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                k79Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var3 = k79Var.H;
                if (ki3Var3 != null) {
                    ki3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                k79Var.getClass();
                k79Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ki3 ki3Var4 = k79Var.H;
                if (ki3Var4 != null) {
                    ki3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                k79Var.getClass();
                k79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k79Var.F = true;
                ki3 ki3Var5 = k79Var.H;
                if (ki3Var5 != null) {
                    ki3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                k79Var.getClass();
                k79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k79Var.F = false;
                ki3 ki3Var6 = k79Var.H;
                if (ki3Var6 != null) {
                    ki3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                k79Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var7 = k79Var.H;
                if (ki3Var7 != null) {
                    ki3Var7.invalidate();
                }
                bn0 bn0Var = k79Var.I;
                if (bn0Var != null) {
                    bn0Var.invalidate();
                    return;
                }
                return;
            default:
                k79Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var8 = k79Var.H;
                if (ki3Var8 != null) {
                    ki3Var8.invalidate();
                }
                bn0 bn0Var2 = k79Var.I;
                if (bn0Var2 != null) {
                    bn0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
