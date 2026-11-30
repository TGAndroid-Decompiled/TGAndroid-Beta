package defpackage;

import android.animation.ValueAnimator;
public final class k09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m09 b;

    public k09(m09 m09Var, byte b) {
        this.a = b;
        this.b = m09Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m09 m09Var = this.b;
        switch (b) {
            case 0:
                m09Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var = m09Var.H;
                if (xf3Var != null) {
                    xf3Var.invalidate();
                    return;
                }
                return;
            case 1:
                m09Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var2 = m09Var.H;
                if (xf3Var2 != null) {
                    xf3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                m09Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var3 = m09Var.H;
                if (xf3Var3 != null) {
                    xf3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                m09Var.getClass();
                m09Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                xf3 xf3Var4 = m09Var.H;
                if (xf3Var4 != null) {
                    xf3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                m09Var.getClass();
                m09Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m09Var.F = true;
                xf3 xf3Var5 = m09Var.H;
                if (xf3Var5 != null) {
                    xf3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                m09Var.getClass();
                m09Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m09Var.F = false;
                xf3 xf3Var6 = m09Var.H;
                if (xf3Var6 != null) {
                    xf3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                m09Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var7 = m09Var.H;
                if (xf3Var7 != null) {
                    xf3Var7.invalidate();
                }
                sl0 sl0Var = m09Var.I;
                if (sl0Var != null) {
                    sl0Var.invalidate();
                    return;
                }
                return;
            default:
                m09Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3 xf3Var8 = m09Var.H;
                if (xf3Var8 != null) {
                    xf3Var8.invalidate();
                }
                sl0 sl0Var2 = m09Var.I;
                if (sl0Var2 != null) {
                    sl0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
