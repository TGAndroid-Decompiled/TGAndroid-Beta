package defpackage;

import android.animation.ValueAnimator;
public final class pm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cw1 b;
    public final fm1 c;

    public pm1(cw1 cw1Var, fm1 fm1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = fm1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fm1 fm1Var = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.Z9 = pl.M(30.0f) * floatValue;
                cw1Var.N7();
                fm1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.Z9 = pl.M(30.0f) * floatValue2;
                cw1Var.N7();
                cw1Var.P7();
                fm1Var.setAlpha(floatValue2);
                return;
        }
    }
}
