package defpackage;

import android.animation.ValueAnimator;
public final class uh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xh5 b;

    public uh5(xh5 xh5Var, byte b) {
        this.a = b;
        this.b = xh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        xh5 xh5Var = this.b;
        switch (b) {
            case 0:
                xh5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh5Var.invalidate();
                return;
            default:
                xh5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh5Var.c = floatValue;
                vf5 vf5Var = xh5Var.k0;
                vf5Var.q3.setAlpha(1.0f - floatValue);
                pe5 pe5Var = vf5Var.D1;
                if (pe5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                pe5Var.setAlpha((1.0f - vf5Var.P3.c) * f);
                vf5Var.t1(vf5Var.o2);
                xh5Var.j();
                return;
        }
    }
}
