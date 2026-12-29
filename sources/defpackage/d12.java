package defpackage;

import android.animation.ValueAnimator;
public final class d12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final w22 b;

    public d12(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.P1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                w22Var.F();
                w22Var.b.invalidate();
                return;
            case 2:
                w22Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w22Var.E(w22Var.r3.a);
                return;
            case 3:
                w22Var.w1();
                return;
            default:
                w22Var.w1();
                return;
        }
    }
}
