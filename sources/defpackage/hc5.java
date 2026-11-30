package defpackage;

import android.animation.ValueAnimator;
public final class hc5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kc5 b;

    public hc5(kc5 kc5Var, byte b) {
        this.a = b;
        this.b = kc5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        kc5 kc5Var = this.b;
        switch (b) {
            case 0:
                kc5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc5Var.invalidate();
                return;
            default:
                kc5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc5Var.c = floatValue;
                ha5 ha5Var = kc5Var.k0;
                ha5Var.u3.setAlpha(1.0f - floatValue);
                b95 b95Var = ha5Var.H1;
                if (b95Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                b95Var.setAlpha((1.0f - ha5Var.T3.c) * f);
                ha5Var.z1(ha5Var.s2);
                kc5Var.j();
                return;
        }
    }
}
