package defpackage;

import android.animation.ValueAnimator;
public final class oj8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qj8 b;

    public oj8(qj8 qj8Var, byte b) {
        this.a = b;
        this.b = qj8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qj8 qj8Var = this.b;
        switch (b) {
            case 0:
                qj8Var.getClass();
                qj8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj8Var.invalidate();
                return;
            default:
                qj8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj8Var.invalidate();
                return;
        }
    }
}
