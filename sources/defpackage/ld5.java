package defpackage;

import android.animation.ValueAnimator;
public final class ld5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final od5 b;

    public ld5(od5 od5Var, byte b) {
        this.a = b;
        this.b = od5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        od5 od5Var = this.b;
        switch (b) {
            case 0:
                od5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                od5Var.invalidate();
                return;
            default:
                od5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                od5Var.c = floatValue;
                lb5 lb5Var = od5Var.k0;
                lb5Var.u3.setAlpha(1.0f - floatValue);
                fa5 fa5Var = lb5Var.H1;
                if (fa5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                fa5Var.setAlpha((1.0f - lb5Var.T3.c) * f);
                lb5Var.z1(lb5Var.s2);
                od5Var.j();
                return;
        }
    }
}
