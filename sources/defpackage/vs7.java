package defpackage;

import android.animation.ValueAnimator;
public final class vs7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final st7 b;

    public vs7(st7 st7Var, byte b) {
        this.a = b;
        this.b = st7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                st7Var.m2();
                return;
            default:
                st7Var.v1();
                return;
        }
    }
}
