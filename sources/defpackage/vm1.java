package defpackage;

import android.animation.ValueAnimator;
public final class vm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gw1 b;
    public final lm1 c;

    public vm1(gw1 gw1Var, lm1 lm1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = lm1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lm1 lm1Var = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.ca = bm.M(30.0f) * floatValue;
                gw1Var.K7();
                lm1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.ca = bm.M(30.0f) * floatValue2;
                gw1Var.K7();
                gw1Var.M7();
                lm1Var.setAlpha(floatValue2);
                return;
        }
    }
}
