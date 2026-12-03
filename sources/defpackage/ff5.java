package defpackage;

import android.animation.ValueAnimator;
public final class ff5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final if5 b;

    public ff5(if5 if5Var, byte b) {
        this.a = b;
        this.b = if5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        if5 if5Var = this.b;
        switch (b) {
            case 0:
                if5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if5Var.invalidate();
                return;
            default:
                if5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if5Var.c = floatValue;
                fd5 fd5Var = if5Var.k0;
                fd5Var.q3.setAlpha(1.0f - floatValue);
                yb5 yb5Var = fd5Var.D1;
                if (yb5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                yb5Var.setAlpha((1.0f - fd5Var.P3.c) * f);
                fd5Var.t1(fd5Var.o2);
                if5Var.j();
                return;
        }
    }
}
