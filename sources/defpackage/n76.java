package defpackage;

import android.animation.ValueAnimator;
public final class n76 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q76 b;
    public final p76 c;

    public n76(q76 q76Var, p76 p76Var, byte b) {
        this.a = b;
        this.b = q76Var;
        this.c = p76Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p76 p76Var = this.c;
        q76 q76Var = this.b;
        switch (b) {
            case 0:
                p76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q76Var.invalidate();
                return;
            default:
                q76Var.getClass();
                p76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q76Var.invalidate();
                return;
        }
    }
}
