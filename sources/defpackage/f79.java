package defpackage;

import android.animation.ValueAnimator;
public final class f79 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h79 b;

    public f79(h79 h79Var, byte b) {
        this.a = b;
        this.b = h79Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h79 h79Var = this.b;
        switch (b) {
            case 0:
                h79Var.p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var = h79Var.H;
                if (ji3Var != null) {
                    ji3Var.invalidate();
                    return;
                }
                return;
            case 1:
                h79Var.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var2 = h79Var.H;
                if (ji3Var2 != null) {
                    ji3Var2.invalidate();
                    return;
                }
                return;
            case 2:
                h79Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var3 = h79Var.H;
                if (ji3Var3 != null) {
                    ji3Var3.invalidate();
                    return;
                }
                return;
            case 3:
                h79Var.getClass();
                h79Var.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ji3 ji3Var4 = h79Var.H;
                if (ji3Var4 != null) {
                    ji3Var4.invalidate();
                    return;
                }
                return;
            case 4:
                h79Var.getClass();
                h79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h79Var.F = true;
                ji3 ji3Var5 = h79Var.H;
                if (ji3Var5 != null) {
                    ji3Var5.invalidate();
                    return;
                }
                return;
            case 5:
                h79Var.getClass();
                h79Var.D = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h79Var.F = false;
                ji3 ji3Var6 = h79Var.H;
                if (ji3Var6 != null) {
                    ji3Var6.invalidate();
                    return;
                }
                return;
            case 6:
                h79Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var7 = h79Var.H;
                if (ji3Var7 != null) {
                    ji3Var7.invalidate();
                }
                bn0 bn0Var = h79Var.I;
                if (bn0Var != null) {
                    bn0Var.invalidate();
                    return;
                }
                return;
            default:
                h79Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji3 ji3Var8 = h79Var.H;
                if (ji3Var8 != null) {
                    ji3Var8.invalidate();
                }
                bn0 bn0Var2 = h79Var.I;
                if (bn0Var2 != null) {
                    bn0Var2.invalidate();
                    return;
                }
                return;
        }
    }
}
