package defpackage;

import android.animation.ValueAnimator;
public final class gf5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jf5 b;

    public gf5(jf5 jf5Var, byte b) {
        this.a = b;
        this.b = jf5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        jf5 jf5Var = this.b;
        switch (b) {
            case 0:
                jf5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf5Var.invalidate();
                return;
            default:
                jf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf5Var.c = floatValue;
                rd5 rd5Var = jf5Var.n0;
                rd5Var.t3.setAlpha(1.0f - floatValue);
                pz0 pz0Var = rd5Var.G1;
                if (pz0Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                pz0Var.setAlpha((1.0f - rd5Var.S3.c) * f);
                rd5Var.u1(rd5Var.r2);
                jf5Var.j();
                return;
        }
    }
}
