package defpackage;

import android.animation.ValueAnimator;
public final class c32 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y42 b;

    public c32(y42 y42Var, byte b) {
        this.a = b;
        this.b = y42Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                y42Var.P1.invalidate();
                return;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                y42Var.G();
                y42Var.b.invalidate();
                return;
            case 2:
                y42Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y42Var.F(y42Var.r3.a);
                return;
            case 3:
                y42Var.w1();
                return;
            default:
                y42Var.w1();
                return;
        }
    }
}
