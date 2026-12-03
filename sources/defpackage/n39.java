package defpackage;

import android.animation.ValueAnimator;
public final class n39 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p39 b;

    public n39(p39 p39Var, byte b) {
        this.a = b;
        this.b = p39Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p39 p39Var = this.b;
        switch (b) {
            case 0:
                p39Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var = p39Var.H;
                if (mh3Var != null) {
                    mh3Var.invalidate();
                    return;
                }
                return;
            case 1:
                p39Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var2 = p39Var.H;
                if (mh3Var2 != null) {
                    mh3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                p39Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var3 = p39Var.H;
                if (mh3Var3 != null) {
                    mh3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                p39Var.getClass();
                p39Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                mh3 mh3Var4 = p39Var.H;
                if (mh3Var4 != null) {
                    mh3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                p39Var.getClass();
                p39Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p39Var.F = true;
                mh3 mh3Var5 = p39Var.H;
                if (mh3Var5 != null) {
                    mh3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                p39Var.getClass();
                p39Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p39Var.F = false;
                mh3 mh3Var6 = p39Var.H;
                if (mh3Var6 != null) {
                    mh3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                p39Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var7 = p39Var.H;
                if (mh3Var7 != null) {
                    mh3Var7.invalidate();
                }
                pm0 pm0Var = p39Var.I;
                if (pm0Var != null) {
                    pm0Var.invalidate();
                    return;
                }
                return;
            default:
                p39Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3 mh3Var8 = p39Var.H;
                if (mh3Var8 != null) {
                    mh3Var8.invalidate();
                }
                pm0 pm0Var2 = p39Var.I;
                if (pm0Var2 != null) {
                    pm0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
