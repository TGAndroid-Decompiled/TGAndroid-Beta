package defpackage;

import android.animation.ValueAnimator;
public final class um1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gw1 b;
    public final km1 c;

    public um1(gw1 gw1Var, km1 km1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = km1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        km1 km1Var = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.Z9 = ul.M(30.0f) * floatValue;
                gw1Var.N7();
                km1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gw1Var.Z9 = ul.M(30.0f) * floatValue2;
                gw1Var.N7();
                gw1Var.P7();
                km1Var.setAlpha(floatValue2);
                return;
        }
    }
}
