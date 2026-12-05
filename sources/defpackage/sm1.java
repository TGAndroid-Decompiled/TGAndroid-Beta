package defpackage;

import android.animation.ValueAnimator;
public final class sm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bw1 b;

    public sm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Uc();
                return;
            case 1:
                bw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.N7();
                return;
            case 2:
                bw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.N7();
                return;
            case 3:
                bw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Uc();
                return;
            default:
                bw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pu1 pu1Var = bw1Var.m1;
                if (pu1Var != null) {
                    pu1Var.invalidate();
                    bw1Var.A0.invalidate();
                    return;
                }
                return;
        }
    }
}
