package defpackage;

import android.animation.ValueAnimator;
public final class em1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ov1 b;

    public em1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.Rc();
                return;
            case 1:
                ov1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.M7();
                return;
            case 2:
                ov1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.M7();
                return;
            case 3:
                ov1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.Rc();
                return;
            default:
                ov1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cu1 cu1Var = ov1Var.m1;
                if (cu1Var != null) {
                    cu1Var.invalidate();
                    ov1Var.A0.invalidate();
                    return;
                }
                return;
        }
    }
}
