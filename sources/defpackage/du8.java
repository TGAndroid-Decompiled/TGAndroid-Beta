package defpackage;

import android.animation.ValueAnimator;
public final class du8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hu8 b;

    public du8(hu8 hu8Var, byte b) {
        this.a = b;
        this.b = hu8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hu8 hu8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hu8Var.E2.getLayoutParams().height = bm.X1(floatValue, hu8Var.F2[0].getHeight(), hu8Var.F2[1].getHeight());
                hu8Var.E2.requestLayout();
                return;
            default:
                hu8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hu8Var.c.invalidate();
                return;
        }
    }
}
