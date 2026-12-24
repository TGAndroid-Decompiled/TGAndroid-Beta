package defpackage;

import android.animation.ValueAnimator;
public final class uv8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yv8 b;

    public uv8(yv8 yv8Var, byte b) {
        this.a = b;
        this.b = yv8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv8 yv8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv8Var.E2.getLayoutParams().height = bm.Y1(floatValue, yv8Var.F2[0].getHeight(), yv8Var.F2[1].getHeight());
                yv8Var.E2.requestLayout();
                return;
            default:
                yv8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv8Var.c.invalidate();
                return;
        }
    }
}
