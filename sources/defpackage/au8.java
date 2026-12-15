package defpackage;

import android.animation.ValueAnimator;
public final class au8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eu8 b;

    public au8(eu8 eu8Var, byte b) {
        this.a = b;
        this.b = eu8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eu8 eu8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eu8Var.E2.getLayoutParams().height = bm.X1(floatValue, eu8Var.F2[0].getHeight(), eu8Var.F2[1].getHeight());
                eu8Var.E2.requestLayout();
                return;
            default:
                eu8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eu8Var.c.invalidate();
                return;
        }
    }
}
