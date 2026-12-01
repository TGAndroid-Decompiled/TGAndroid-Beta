package defpackage;

import android.animation.ValueAnimator;
public final class tp8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xp8 b;

    public tp8(xp8 xp8Var, byte b) {
        this.a = b;
        this.b = xp8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xp8 xp8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xp8Var.E2.getLayoutParams().height = gl.V1(floatValue, xp8Var.F2[0].getHeight(), xp8Var.F2[1].getHeight());
                xp8Var.E2.requestLayout();
                return;
            default:
                xp8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xp8Var.c.invalidate();
                return;
        }
    }
}
