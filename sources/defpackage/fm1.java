package defpackage;

import android.animation.ValueAnimator;
public final class fm1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wu1 b;
    public final wl1 c;

    public fm1(wu1 wu1Var, wl1 wl1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = wl1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wl1 wl1Var = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.ja = pm.M(30.0f) * floatValue;
                wu1Var.W7();
                wl1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.ja = pm.M(30.0f) * floatValue2;
                wu1Var.W7();
                wu1Var.Y7();
                wl1Var.setAlpha(floatValue2);
                return;
        }
    }
}
