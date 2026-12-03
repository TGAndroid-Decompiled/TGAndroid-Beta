package defpackage;

import android.animation.ValueAnimator;
public final class a12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x22 b;

    public a12(x22 x22Var, byte b) {
        this.a = b;
        this.b = x22Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                x22Var.M1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                x22Var.H();
                x22Var.b.invalidate();
                return;
            case 2:
                x22Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x22Var.F(x22Var.o3.a);
                return;
            case 3:
                x22Var.w1();
                return;
            default:
                x22Var.w1();
                return;
        }
    }
}
