package defpackage;

import android.animation.ValueAnimator;
public final class df5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gf5 b;

    public df5(gf5 gf5Var, byte b) {
        this.a = b;
        this.b = gf5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        gf5 gf5Var = this.b;
        switch (b) {
            case 0:
                gf5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gf5Var.invalidate();
                return;
            default:
                gf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gf5Var.c = floatValue;
                dd5 dd5Var = gf5Var.k0;
                dd5Var.q3.setAlpha(1.0f - floatValue);
                wb5 wb5Var = dd5Var.D1;
                if (wb5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                wb5Var.setAlpha((1.0f - dd5Var.P3.c) * f);
                dd5Var.t1(dd5Var.o2);
                gf5Var.j();
                return;
        }
    }
}
