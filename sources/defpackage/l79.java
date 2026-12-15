package defpackage;

import android.animation.ValueAnimator;
public final class l79 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n79 b;

    public l79(n79 n79Var, byte b) {
        this.a = b;
        this.b = n79Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n79 n79Var = this.b;
        switch (b) {
            case 0:
                n79Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var = n79Var.H;
                if (ki3Var != null) {
                    ki3Var.invalidate();
                    return;
                }
                return;
            case 1:
                n79Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var2 = n79Var.H;
                if (ki3Var2 != null) {
                    ki3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                n79Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var3 = n79Var.H;
                if (ki3Var3 != null) {
                    ki3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                n79Var.getClass();
                n79Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ki3 ki3Var4 = n79Var.H;
                if (ki3Var4 != null) {
                    ki3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                n79Var.getClass();
                n79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n79Var.F = true;
                ki3 ki3Var5 = n79Var.H;
                if (ki3Var5 != null) {
                    ki3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                n79Var.getClass();
                n79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n79Var.F = false;
                ki3 ki3Var6 = n79Var.H;
                if (ki3Var6 != null) {
                    ki3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                n79Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var7 = n79Var.H;
                if (ki3Var7 != null) {
                    ki3Var7.invalidate();
                }
                bn0 bn0Var = n79Var.I;
                if (bn0Var != null) {
                    bn0Var.invalidate();
                    return;
                }
                return;
            default:
                n79Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki3 ki3Var8 = n79Var.H;
                if (ki3Var8 != null) {
                    ki3Var8.invalidate();
                }
                bn0 bn0Var2 = n79Var.I;
                if (bn0Var2 != null) {
                    bn0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
