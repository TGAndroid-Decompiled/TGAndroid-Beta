package defpackage;

import android.animation.ValueAnimator;
public final class ng6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qg6 b;
    public final pg6 c;

    public ng6(qg6 qg6Var, pg6 pg6Var, byte b) {
        this.a = b;
        this.b = qg6Var;
        this.c = pg6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pg6 pg6Var = this.c;
        qg6 qg6Var = this.b;
        switch (b) {
            case 0:
                pg6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qg6Var.invalidate();
                return;
            default:
                qg6Var.getClass();
                pg6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qg6Var.invalidate();
                return;
        }
    }
}
