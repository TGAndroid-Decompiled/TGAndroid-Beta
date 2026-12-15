package defpackage;

import android.animation.ValueAnimator;
public final class rh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uh5 b;

    public rh5(uh5 uh5Var, byte b) {
        this.a = b;
        this.b = uh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        uh5 uh5Var = this.b;
        switch (b) {
            case 0:
                uh5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uh5Var.invalidate();
                return;
            default:
                uh5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uh5Var.c = floatValue;
                sf5 sf5Var = uh5Var.k0;
                sf5Var.q3.setAlpha(1.0f - floatValue);
                me5 me5Var = sf5Var.D1;
                if (me5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                me5Var.setAlpha((1.0f - sf5Var.P3.c) * f);
                sf5Var.t1(sf5Var.o2);
                uh5Var.j();
                return;
        }
    }
}
