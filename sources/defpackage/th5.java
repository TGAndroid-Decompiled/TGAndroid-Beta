package defpackage;

import android.animation.ValueAnimator;
public final class th5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wh5 b;

    public th5(wh5 wh5Var, byte b) {
        this.a = b;
        this.b = wh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        wh5 wh5Var = this.b;
        switch (b) {
            case 0:
                wh5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wh5Var.invalidate();
                return;
            default:
                wh5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wh5Var.c = floatValue;
                uf5 uf5Var = wh5Var.k0;
                uf5Var.q3.setAlpha(1.0f - floatValue);
                oe5 oe5Var = uf5Var.D1;
                if (oe5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                oe5Var.setAlpha((1.0f - uf5Var.P3.c) * f);
                uf5Var.t1(uf5Var.o2);
                wh5Var.j();
                return;
        }
    }
}
