package defpackage;

import android.animation.ValueAnimator;
public final class cq7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xq7 b;

    public cq7(xq7 xq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq7Var.x1();
                return;
            default:
                xq7Var.Q0();
                return;
        }
    }
}
