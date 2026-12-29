package defpackage;

import android.animation.ValueAnimator;
public final class au7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xu7 b;

    public au7(xu7 xu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xu7Var.m2();
                return;
            default:
                xu7Var.v1();
                return;
        }
    }
}
