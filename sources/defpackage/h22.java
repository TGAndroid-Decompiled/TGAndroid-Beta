package defpackage;

import android.animation.ValueAnimator;
public final class h22 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d42 b;

    public h22(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                d42Var.P1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                d42Var.F();
                d42Var.b.invalidate();
                return;
            case 2:
                d42Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d42Var.E(d42Var.r3.a);
                return;
            case 3:
                d42Var.w1();
                return;
            default:
                d42Var.w1();
                return;
        }
    }
}
