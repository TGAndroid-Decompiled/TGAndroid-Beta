package defpackage;

import android.animation.ValueAnimator;
public final class je5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final me5 b;

    public je5(me5 me5Var, byte b) {
        this.a = b;
        this.b = me5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        me5 me5Var = this.b;
        switch (b) {
            case 0:
                me5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me5Var.invalidate();
                return;
            default:
                me5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me5Var.c = floatValue;
                jc5 jc5Var = me5Var.k0;
                jc5Var.q3.setAlpha(1.0f - floatValue);
                cb5 cb5Var = jc5Var.D1;
                if (cb5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                cb5Var.setAlpha((1.0f - jc5Var.P3.c) * f);
                jc5Var.t1(jc5Var.o2);
                me5Var.j();
                return;
        }
    }
}
