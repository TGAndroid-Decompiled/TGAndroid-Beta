package defpackage;

import android.animation.ValueAnimator;
public final class nn5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qn5 b;

    public nn5(qn5 qn5Var, byte b) {
        this.a = b;
        this.b = qn5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        qn5 qn5Var = this.b;
        switch (b) {
            case 0:
                qn5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qn5Var.invalidate();
                return;
            default:
                qn5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qn5Var.c = floatValue;
                pl5 pl5Var = qn5Var.n0;
                pl5Var.t3.setAlpha(1.0f - floatValue);
                ik5 ik5Var = pl5Var.G1;
                if (ik5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ik5Var.setAlpha((1.0f - pl5Var.S3.c) * f);
                pl5Var.u1(pl5Var.r2);
                qn5Var.j();
                return;
        }
    }
}
