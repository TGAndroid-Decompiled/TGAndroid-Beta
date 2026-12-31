package defpackage;

import android.animation.ValueAnimator;
public final class jm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wu1 b;

    public jm1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.od();
                return;
            case 1:
                wu1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.W7();
                return;
            case 2:
                wu1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.W7();
                return;
            case 3:
                wu1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.od();
                return;
            default:
                wu1Var.j9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                st1 st1Var = wu1Var.q1;
                if (st1Var != null) {
                    st1Var.invalidate();
                    wu1Var.E0.invalidate();
                    return;
                }
                return;
        }
    }
}
