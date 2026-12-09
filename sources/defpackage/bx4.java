package defpackage;

import android.animation.ValueAnimator;
public final class bx4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kn0 b;

    public bx4(kn0 kn0Var, byte b) {
        this.a = b;
        this.b = kn0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kn0 kn0Var = this.b;
        switch (b) {
            case 0:
                ((mx4) kn0Var.c).invalidate();
                return;
            default:
                ((mx4) kn0Var.c).invalidate();
                return;
        }
    }
}
