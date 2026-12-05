package defpackage;

import android.animation.ValueAnimator;
public final class vr8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zr8 b;

    public vr8(zr8 zr8Var, byte b) {
        this.a = b;
        this.b = zr8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zr8 zr8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zr8Var.E2.getLayoutParams().height = pl.W1(floatValue, zr8Var.F2[0].getHeight(), zr8Var.F2[1].getHeight());
                zr8Var.E2.requestLayout();
                return;
            default:
                zr8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zr8Var.c.invalidate();
                return;
        }
    }
}
