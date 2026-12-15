package defpackage;

import android.animation.ValueAnimator;
public final class ls7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jt7 b;

    public ls7(jt7 jt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jt7Var.f2();
                return;
            default:
                jt7Var.q1();
                return;
        }
    }
}
