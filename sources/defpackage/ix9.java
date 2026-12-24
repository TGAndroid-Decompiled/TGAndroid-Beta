package defpackage;

import android.animation.ValueAnimator;
public final class ix9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lx9 b;

    public ix9(lx9 lx9Var, byte b) {
        this.a = b;
        this.b = lx9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lx9 lx9Var = this.b;
        switch (b) {
            case 0:
                lx9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx9Var.g();
                return;
            default:
                lx9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx9Var.g();
                return;
        }
    }
}
