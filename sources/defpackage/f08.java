package defpackage;

import android.animation.ValueAnimator;
public final class f08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c18 b;

    public f08(c18 c18Var, byte b) {
        this.a = b;
        this.b = c18Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c18Var.m2();
                return;
            default:
                c18Var.v1();
                return;
        }
    }
}
