package defpackage;

import android.animation.ValueAnimator;
public final class t29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v29 b;

    public t29(v29 v29Var, byte b) {
        this.a = b;
        this.b = v29Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v29 v29Var = this.b;
        switch (b) {
            case 0:
                v29Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var = v29Var.H;
                if (tg3Var != null) {
                    tg3Var.invalidate();
                    return;
                }
                return;
            case 1:
                v29Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var2 = v29Var.H;
                if (tg3Var2 != null) {
                    tg3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                v29Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var3 = v29Var.H;
                if (tg3Var3 != null) {
                    tg3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                v29Var.getClass();
                v29Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                tg3 tg3Var4 = v29Var.H;
                if (tg3Var4 != null) {
                    tg3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                v29Var.getClass();
                v29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v29Var.F = true;
                tg3 tg3Var5 = v29Var.H;
                if (tg3Var5 != null) {
                    tg3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                v29Var.getClass();
                v29Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v29Var.F = false;
                tg3 tg3Var6 = v29Var.H;
                if (tg3Var6 != null) {
                    tg3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                v29Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var7 = v29Var.H;
                if (tg3Var7 != null) {
                    tg3Var7.invalidate();
                }
                dm0 dm0Var = v29Var.I;
                if (dm0Var != null) {
                    dm0Var.invalidate();
                    return;
                }
                return;
            default:
                v29Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg3 tg3Var8 = v29Var.H;
                if (tg3Var8 != null) {
                    tg3Var8.invalidate();
                }
                dm0 dm0Var2 = v29Var.I;
                if (dm0Var2 != null) {
                    dm0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
