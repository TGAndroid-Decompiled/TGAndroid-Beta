package defpackage;

import android.animation.ValueAnimator;
public final class oo1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yx1 b;
    public final fo1 c;

    public oo1(yx1 yx1Var, fo1 fo1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = fo1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fo1 fo1Var = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.ia = cn.M(30.0f) * floatValue;
                yx1Var.T7();
                fo1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.ia = cn.M(30.0f) * floatValue2;
                yx1Var.T7();
                yx1Var.V7();
                fo1Var.setAlpha(floatValue2);
                return;
        }
    }
}
