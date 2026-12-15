package defpackage;

import android.animation.ValueAnimator;
public final class ca6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fa6 b;
    public final ea6 c;

    public ca6(fa6 fa6Var, ea6 ea6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
        this.c = ea6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ea6 ea6Var = this.c;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                ea6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fa6Var.invalidate();
                return;
            default:
                fa6Var.getClass();
                ea6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fa6Var.invalidate();
                return;
        }
    }
}
