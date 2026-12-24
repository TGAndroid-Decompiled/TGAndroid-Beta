package defpackage;

import android.animation.ValueAnimator;
public final class f99 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h99 b;

    public f99(h99 h99Var, byte b) {
        this.a = b;
        this.b = h99Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h99 h99Var = this.b;
        switch (b) {
            case 0:
                h99Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3 ii3Var = h99Var.H;
                if (ii3Var != null) {
                    ii3Var.invalidate();
                    return;
                }
                return;
            case 1:
                h99Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3 ii3Var2 = h99Var.H;
                if (ii3Var2 != null) {
                    ii3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                h99Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3 ii3Var3 = h99Var.H;
                if (ii3Var3 != null) {
                    ii3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                h99Var.getClass();
                h99Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ii3 ii3Var4 = h99Var.H;
                if (ii3Var4 != null) {
                    ii3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                h99Var.getClass();
                h99Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h99Var.F = true;
                ii3 ii3Var5 = h99Var.H;
                if (ii3Var5 != null) {
                    ii3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                h99Var.getClass();
                h99Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h99Var.F = false;
                ii3 ii3Var6 = h99Var.H;
                if (ii3Var6 != null) {
                    ii3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                h99Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3 ii3Var7 = h99Var.H;
                if (ii3Var7 != null) {
                    ii3Var7.invalidate();
                }
                zm0 zm0Var = h99Var.I;
                if (zm0Var != null) {
                    zm0Var.invalidate();
                    return;
                }
                return;
            default:
                h99Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii3 ii3Var8 = h99Var.H;
                if (ii3Var8 != null) {
                    ii3Var8.invalidate();
                }
                zm0 zm0Var2 = h99Var.I;
                if (zm0Var2 != null) {
                    zm0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
