package defpackage;

import android.animation.ValueAnimator;
public final class u56 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x56 b;
    public final w56 c;

    public u56(x56 x56Var, w56 w56Var, byte b) {
        this.a = b;
        this.b = x56Var;
        this.c = w56Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w56 w56Var = this.c;
        x56 x56Var = this.b;
        switch (b) {
            case 0:
                w56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x56Var.invalidate();
                return;
            default:
                x56Var.getClass();
                w56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x56Var.invalidate();
                return;
        }
    }
}
