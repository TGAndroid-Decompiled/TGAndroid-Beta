package defpackage;

import android.animation.ValueAnimator;
public final class ht8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lt8 b;

    public ht8(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.E2.getLayoutParams().height = bm.X1(floatValue, lt8Var.F2[0].getHeight(), lt8Var.F2[1].getHeight());
                lt8Var.E2.requestLayout();
                return;
            default:
                lt8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.c.invalidate();
                return;
        }
    }
}
