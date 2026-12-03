package defpackage;

import android.animation.ValueAnimator;
public final class bq7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wq7 b;

    public bq7(wq7 wq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wq7Var.x1();
                return;
            default:
                wq7Var.Q0();
                return;
        }
    }
}
