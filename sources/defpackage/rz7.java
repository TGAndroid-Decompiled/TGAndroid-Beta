package defpackage;

import android.animation.ValueAnimator;
public final class rz7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o08 b;

    public rz7(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o08Var.m2();
                return;
            default:
                o08Var.v1();
                return;
        }
    }
}
