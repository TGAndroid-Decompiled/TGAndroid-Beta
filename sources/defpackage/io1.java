package defpackage;

import android.animation.ValueAnimator;
public final class io1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rx1 b;
    public final zn1 c;

    public io1(rx1 rx1Var, zn1 zn1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = zn1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zn1 zn1Var = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.ja = an.M(30.0f) * floatValue;
                rx1Var.W7();
                zn1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.ja = an.M(30.0f) * floatValue2;
                rx1Var.W7();
                rx1Var.Y7();
                zn1Var.setAlpha(floatValue2);
                return;
        }
    }
}
