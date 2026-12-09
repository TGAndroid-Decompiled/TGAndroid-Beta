package defpackage;

import android.animation.ValueAnimator;
public final class dn1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kw1 b;

    public dn1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.Vc();
                return;
            case 1:
                kw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.N7();
                return;
            case 2:
                kw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.N7();
                return;
            case 3:
                kw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.Vc();
                return;
            default:
                kw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yu1 yu1Var = kw1Var.m1;
                if (yu1Var != null) {
                    yu1Var.invalidate();
                    kw1Var.A0.invalidate();
                    return;
                }
                return;
        }
    }
}
