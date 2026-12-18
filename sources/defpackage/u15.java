package defpackage;

import android.animation.ValueAnimator;
public final class u15 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final co0 b;

    public u15(co0 co0Var, byte b) {
        this.a = b;
        this.b = co0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        co0 co0Var = this.b;
        switch (b) {
            case 0:
                ((e25) co0Var.c).invalidate();
                return;
            default:
                ((e25) co0Var.c).invalidate();
                return;
        }
    }
}
