package defpackage;

import android.animation.ValueAnimator;
public final class sn5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vn5 b;

    public sn5(vn5 vn5Var, byte b) {
        this.a = b;
        this.b = vn5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        vn5 vn5Var = this.b;
        switch (b) {
            case 0:
                vn5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn5Var.invalidate();
                return;
            default:
                vn5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn5Var.c = floatValue;
                ul5 ul5Var = vn5Var.n0;
                ul5Var.t3.setAlpha(1.0f - floatValue);
                nk5 nk5Var = ul5Var.G1;
                if (nk5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                nk5Var.setAlpha((1.0f - ul5Var.S3.c) * f);
                ul5Var.u1(ul5Var.r2);
                vn5Var.j();
                return;
        }
    }
}
