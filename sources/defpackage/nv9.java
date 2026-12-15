package defpackage;

import android.animation.ValueAnimator;
public final class nv9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qv9 b;

    public nv9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                qv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qv9Var.g();
                return;
            default:
                qv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qv9Var.g();
                return;
        }
    }
}
