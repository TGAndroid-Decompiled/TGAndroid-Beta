package defpackage;

import android.animation.ValueAnimator;
public final class e32 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a52 b;

    public e32(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                a52Var.P1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                a52Var.G();
                a52Var.b.invalidate();
                return;
            case 2:
                a52Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a52Var.F(a52Var.r3.a);
                return;
            case 3:
                a52Var.w1();
                return;
            default:
                a52Var.w1();
                return;
        }
    }
}
