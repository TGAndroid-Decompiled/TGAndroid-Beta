package defpackage;

import android.animation.ValueAnimator;
public final class tt7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final su7 b;

    public tt7(su7 su7Var, byte b) {
        this.a = b;
        this.b = su7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                su7Var.f2();
                return;
            default:
                su7Var.o1();
                return;
        }
    }
}
