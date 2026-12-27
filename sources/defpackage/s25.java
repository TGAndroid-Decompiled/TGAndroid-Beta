package defpackage;

import android.animation.ValueAnimator;
public final class s25 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yo0 b;

    public s25(yo0 yo0Var, byte b) {
        this.a = b;
        this.b = yo0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yo0 yo0Var = this.b;
        switch (b) {
            case 0:
                ((c35) yo0Var.c).invalidate();
                return;
            default:
                ((c35) yo0Var.c).invalidate();
                return;
        }
    }
}
