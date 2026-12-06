package defpackage;

import android.animation.ValueAnimator;
public final class sf5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vf5 b;

    public sf5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                vf5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5Var.invalidate();
                return;
            default:
                vf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5Var.c = floatValue;
                td5 td5Var = vf5Var.k0;
                td5Var.q3.setAlpha(1.0f - floatValue);
                mc5 mc5Var = td5Var.D1;
                if (mc5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                mc5Var.setAlpha((1.0f - td5Var.P3.c) * f);
                td5Var.t1(td5Var.o2);
                vf5Var.j();
                return;
        }
    }
}
