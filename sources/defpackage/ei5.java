package defpackage;

import android.animation.ValueAnimator;
public final class ei5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hi5 b;

    public ei5(hi5 hi5Var, byte b) {
        this.a = b;
        this.b = hi5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        hi5 hi5Var = this.b;
        switch (b) {
            case 0:
                hi5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hi5Var.invalidate();
                return;
            default:
                hi5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hi5Var.c = floatValue;
                og5 og5Var = hi5Var.n0;
                og5Var.t3.setAlpha(1.0f - floatValue);
                a01 a01Var = og5Var.G1;
                if (a01Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                a01Var.setAlpha((1.0f - og5Var.S3.c) * f);
                og5Var.u1(og5Var.r2);
                hi5Var.j();
                return;
        }
    }
}
