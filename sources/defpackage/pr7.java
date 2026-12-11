package defpackage;

import android.animation.ValueAnimator;
public final class pr7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ms7 b;

    public pr7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ms7Var.g2();
                return;
            default:
                ms7Var.r1();
                return;
        }
    }
}
