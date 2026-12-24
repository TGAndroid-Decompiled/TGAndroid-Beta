package defpackage;

import android.animation.ValueAnimator;
public final class hi5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ki5 b;

    public hi5(ki5 ki5Var, byte b) {
        this.a = b;
        this.b = ki5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        ki5 ki5Var = this.b;
        switch (b) {
            case 0:
                ki5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki5Var.invalidate();
                return;
            default:
                ki5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki5Var.c = floatValue;
                jg5 jg5Var = ki5Var.k0;
                jg5Var.q3.setAlpha(1.0f - floatValue);
                bf5 bf5Var = jg5Var.D1;
                if (bf5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bf5Var.setAlpha((1.0f - jg5Var.P3.c) * f);
                jg5Var.u1(jg5Var.o2);
                ki5Var.j();
                return;
        }
    }
}
