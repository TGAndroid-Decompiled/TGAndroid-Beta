package defpackage;

import android.animation.ValueAnimator;
public final class ac3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ic3 b;

    public ac3(ic3 ic3Var, na9 na9Var, byte b) {
        this.a = b;
        this.b = ic3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ic3 ic3Var = this.b;
        switch (b) {
            case 0:
                ic3Var.Q();
                return;
            default:
                ic3Var.M();
                return;
        }
    }
}
