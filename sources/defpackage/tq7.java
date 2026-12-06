package defpackage;

import android.animation.ValueAnimator;
public final class tq7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rr7 b;

    public tq7(rr7 rr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rr7Var.b2();
                return;
            default:
                rr7Var.n1();
                return;
        }
    }
}
