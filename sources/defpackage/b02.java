package defpackage;

import android.animation.ValueAnimator;
public final class b02 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s12 b;

    public b02(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.M1();
                return;
            case 1:
                s12Var.A2.invalidate();
                return;
            case 2:
                k12 k12Var = s12Var.v2;
                m42 m42Var = s12Var.q2;
                if (k12Var == m42Var && m42Var != null) {
                    m42Var.invalidate();
                    return;
                }
                return;
            case 3:
                s12Var.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ex0 ex0Var = s12Var.c;
                if (ex0Var != null) {
                    ex0Var.invalidate();
                    return;
                }
                return;
            case 4:
                s12Var.v1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                s12Var.M1();
                return;
        }
    }
}
