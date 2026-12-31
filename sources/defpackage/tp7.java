package defpackage;

import android.animation.ValueAnimator;
public final class tp7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rq7 b;

    public tp7(rq7 rq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rq7Var.m2();
                return;
            default:
                rq7Var.v1();
                return;
        }
    }
}
