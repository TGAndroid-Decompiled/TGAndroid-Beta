package defpackage;

import android.animation.ValueAnimator;
public final class bu8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fu8 b;

    public bu8(fu8 fu8Var, byte b) {
        this.a = b;
        this.b = fu8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fu8 fu8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fu8Var.E2.getLayoutParams().height = bm.X1(floatValue, fu8Var.F2[0].getHeight(), fu8Var.F2[1].getHeight());
                fu8Var.E2.requestLayout();
                return;
            default:
                fu8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fu8Var.c.invalidate();
                return;
        }
    }
}
