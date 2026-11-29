package defpackage;

import android.animation.ValueAnimator;
public final class dd5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gd5 b;

    public dd5(gd5 gd5Var, byte b) {
        this.a = b;
        this.b = gd5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        gd5 gd5Var = this.b;
        switch (b) {
            case 0:
                gd5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd5Var.invalidate();
                return;
            default:
                gd5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd5Var.c = floatValue;
                db5 db5Var = gd5Var.k0;
                db5Var.u3.setAlpha(1.0f - floatValue);
                w95 w95Var = db5Var.H1;
                if (w95Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                w95Var.setAlpha((1.0f - db5Var.T3.c) * f);
                db5Var.z1(db5Var.s2);
                gd5Var.j();
                return;
        }
    }
}
