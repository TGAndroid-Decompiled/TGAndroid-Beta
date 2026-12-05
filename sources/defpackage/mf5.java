package defpackage;

import android.animation.ValueAnimator;
public final class mf5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pf5 b;

    public mf5(pf5 pf5Var, byte b) {
        this.a = b;
        this.b = pf5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        pf5 pf5Var = this.b;
        switch (b) {
            case 0:
                pf5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf5Var.invalidate();
                return;
            default:
                pf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf5Var.c = floatValue;
                nd5 nd5Var = pf5Var.k0;
                nd5Var.q3.setAlpha(1.0f - floatValue);
                gc5 gc5Var = nd5Var.D1;
                if (gc5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                gc5Var.setAlpha((1.0f - nd5Var.P3.c) * f);
                nd5Var.t1(nd5Var.o2);
                pf5Var.j();
                return;
        }
    }
}
