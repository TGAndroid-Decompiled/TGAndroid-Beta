package defpackage;

import android.animation.ValueAnimator;
public final class pm5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sm5 b;

    public pm5(sm5 sm5Var, byte b) {
        this.a = b;
        this.b = sm5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        sm5 sm5Var = this.b;
        switch (b) {
            case 0:
                sm5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm5Var.invalidate();
                return;
            default:
                sm5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm5Var.c = floatValue;
                rk5 rk5Var = sm5Var.n0;
                rk5Var.t3.setAlpha(1.0f - floatValue);
                kj5 kj5Var = rk5Var.G1;
                if (kj5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                kj5Var.setAlpha((1.0f - rk5Var.S3.c) * f);
                rk5Var.t1(rk5Var.r2);
                sm5Var.j();
                return;
        }
    }
}
