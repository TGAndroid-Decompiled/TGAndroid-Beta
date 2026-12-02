package defpackage;

import android.animation.ValueAnimator;
public final class ef5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hf5 b;

    public ef5(hf5 hf5Var, byte b) {
        this.a = b;
        this.b = hf5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        hf5 hf5Var = this.b;
        switch (b) {
            case 0:
                hf5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf5Var.invalidate();
                return;
            default:
                hf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf5Var.c = floatValue;
                ed5 ed5Var = hf5Var.k0;
                ed5Var.q3.setAlpha(1.0f - floatValue);
                xb5 xb5Var = ed5Var.D1;
                if (xb5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xb5Var.setAlpha((1.0f - ed5Var.P3.c) * f);
                ed5Var.t1(ed5Var.o2);
                hf5Var.j();
                return;
        }
    }
}
