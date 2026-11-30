package defpackage;

import android.animation.ValueAnimator;
public final class t19 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v19 b;

    public t19(v19 v19Var, byte b) {
        this.a = b;
        this.b = v19Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v19 v19Var = this.b;
        switch (b) {
            case 0:
                v19Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3 ag3Var = v19Var.H;
                if (ag3Var != null) {
                    ag3Var.invalidate();
                    return;
                }
                return;
            case 1:
                v19Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3 ag3Var2 = v19Var.H;
                if (ag3Var2 != null) {
                    ag3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                v19Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3 ag3Var3 = v19Var.H;
                if (ag3Var3 != null) {
                    ag3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                v19Var.getClass();
                v19Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ag3 ag3Var4 = v19Var.H;
                if (ag3Var4 != null) {
                    ag3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                v19Var.getClass();
                v19Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v19Var.F = true;
                ag3 ag3Var5 = v19Var.H;
                if (ag3Var5 != null) {
                    ag3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                v19Var.getClass();
                v19Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v19Var.F = false;
                ag3 ag3Var6 = v19Var.H;
                if (ag3Var6 != null) {
                    ag3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                v19Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3 ag3Var7 = v19Var.H;
                if (ag3Var7 != null) {
                    ag3Var7.invalidate();
                }
                sl0 sl0Var = v19Var.I;
                if (sl0Var != null) {
                    sl0Var.invalidate();
                    return;
                }
                return;
            default:
                v19Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3 ag3Var8 = v19Var.H;
                if (ag3Var8 != null) {
                    ag3Var8.invalidate();
                }
                sl0 sl0Var2 = v19Var.I;
                if (sl0Var2 != null) {
                    sl0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
