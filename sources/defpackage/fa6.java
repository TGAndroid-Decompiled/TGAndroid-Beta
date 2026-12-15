package defpackage;

import android.animation.ValueAnimator;
public final class fa6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ia6 b;
    public final ha6 c;

    public fa6(ia6 ia6Var, ha6 ha6Var, byte b) {
        this.a = b;
        this.b = ia6Var;
        this.c = ha6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ha6 ha6Var = this.c;
        ia6 ia6Var = this.b;
        switch (b) {
            case 0:
                ha6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ia6Var.invalidate();
                return;
            default:
                ia6Var.getClass();
                ha6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ia6Var.invalidate();
                return;
        }
    }
}
