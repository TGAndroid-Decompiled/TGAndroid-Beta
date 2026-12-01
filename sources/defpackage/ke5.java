package defpackage;

import android.animation.ValueAnimator;
public final class ke5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ne5 b;

    public ke5(ne5 ne5Var, byte b) {
        this.a = b;
        this.b = ne5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                ne5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne5Var.invalidate();
                return;
            default:
                ne5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne5Var.c = floatValue;
                jc5 jc5Var = ne5Var.k0;
                jc5Var.q3.setAlpha(1.0f - floatValue);
                db5 db5Var = jc5Var.D1;
                if (db5Var.getTag() != null) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                db5Var.setAlpha((1.0f - jc5Var.P3.c) * f);
                jc5Var.t1(jc5Var.o2);
                ne5Var.j();
                return;
        }
    }
}
