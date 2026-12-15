package defpackage;

import android.animation.ValueAnimator;
public final class ne3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ve3 b;

    public ne3(ve3 ve3Var, bh9 bh9Var, byte b) {
        this.a = b;
        this.b = ve3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ve3 ve3Var = this.b;
        switch (b) {
            case 0:
                ve3Var.Q();
                return;
            default:
                ve3Var.M();
                return;
        }
    }
}
