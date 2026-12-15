package defpackage;

import android.animation.ValueAnimator;
public final class dg1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eg1 b;

    public dg1(eg1 eg1Var, byte b) {
        this.a = b;
        this.b = eg1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eg1 eg1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eg1Var.n = floatValue;
                eg1Var.f.setTranslationX(floatValue * bm.M(16.0f));
                eg1Var.d.setAlpha(eg1Var.n);
                return;
            default:
                eg1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = gyb.t6;
                cyb cybVar = eg1Var.b;
                int f = hp2.f(eg1Var.F, gyb.u0(i, cybVar), gyb.u0(gyb.h6, cybVar));
                eg1Var.e.b(f);
                eg1Var.f.setTextColor(f);
                return;
        }
    }
}
