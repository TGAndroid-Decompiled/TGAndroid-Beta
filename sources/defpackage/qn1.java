package defpackage;

import android.animation.ValueAnimator;
public final class qn1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zw1 b;
    public final hn1 c;

    public qn1(zw1 zw1Var, hn1 hn1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = hn1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hn1 hn1Var = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.ga = cm.M(30.0f) * floatValue;
                zw1Var.R7();
                hn1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.ga = cm.M(30.0f) * floatValue2;
                zw1Var.R7();
                zw1Var.T7();
                hn1Var.setAlpha(floatValue2);
                return;
        }
    }
}
