package defpackage;

import android.animation.ValueAnimator;
public final class ol1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cv1 b;
    public final fl1 c;

    public ol1(cv1 cv1Var, fl1 fl1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = fl1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fl1 fl1Var = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Z9 = hl.M(30.0f) * floatValue;
                cv1Var.M7();
                fl1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Z9 = hl.M(30.0f) * floatValue2;
                cv1Var.M7();
                cv1Var.O7();
                fl1Var.setAlpha(floatValue2);
                return;
        }
    }
}
