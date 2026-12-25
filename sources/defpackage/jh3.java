package defpackage;

import android.animation.ValueAnimator;
public final class jh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rh3 b;

    public jh3(rh3 rh3Var, vo9 vo9Var, byte b) {
        this.a = b;
        this.b = rh3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rh3 rh3Var = this.b;
        switch (b) {
            case 0:
                rh3Var.Q();
                return;
            default:
                rh3Var.M();
                return;
        }
    }
}
