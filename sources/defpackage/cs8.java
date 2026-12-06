package defpackage;

import android.animation.ValueAnimator;
public final class cs8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gs8 b;

    public cs8(gs8 gs8Var, byte b) {
        this.a = b;
        this.b = gs8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gs8 gs8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gs8Var.E2.getLayoutParams().height = ul.W1(floatValue, gs8Var.F2[0].getHeight(), gs8Var.F2[1].getHeight());
                gs8Var.E2.requestLayout();
                return;
            default:
                gs8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gs8Var.c.invalidate();
                return;
        }
    }
}
