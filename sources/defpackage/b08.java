package defpackage;

import android.animation.ValueAnimator;
public final class b08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y08 b;

    public b08(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y08Var.m2();
                return;
            default:
                y08Var.v1();
                return;
        }
    }
}
