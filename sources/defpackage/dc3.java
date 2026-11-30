package defpackage;

import android.animation.ValueAnimator;
public final class dc3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lc3 b;

    public dc3(lc3 lc3Var, ub9 ub9Var, byte b) {
        this.a = b;
        this.b = lc3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lc3 lc3Var = this.b;
        switch (b) {
            case 0:
                lc3Var.Q();
                return;
            default:
                lc3Var.M();
                return;
        }
    }
}
