package defpackage;

import android.animation.ValueAnimator;
public final class c12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v22 b;

    public c12(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                v22Var.P1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                v22Var.F();
                v22Var.b.invalidate();
                return;
            case 2:
                v22Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v22Var.E(v22Var.r3.a);
                return;
            case 3:
                v22Var.w1();
                return;
            default:
                v22Var.w1();
                return;
        }
    }
}
