package defpackage;

import android.animation.ValueAnimator;
public final class ci5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fi5 b;

    public ci5(fi5 fi5Var, byte b) {
        this.a = b;
        this.b = fi5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        fi5 fi5Var = this.b;
        switch (b) {
            case 0:
                fi5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi5Var.invalidate();
                return;
            default:
                fi5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi5Var.c = floatValue;
                mg5 mg5Var = fi5Var.n0;
                mg5Var.t3.setAlpha(1.0f - floatValue);
                a01 a01Var = mg5Var.G1;
                if (a01Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                a01Var.setAlpha((1.0f - mg5Var.S3.c) * f);
                mg5Var.u1(mg5Var.r2);
                fi5Var.j();
                return;
        }
    }
}
