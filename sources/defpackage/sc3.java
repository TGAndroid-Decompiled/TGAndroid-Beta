package defpackage;

import android.animation.ValueAnimator;
public final class sc3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ad3 b;

    public sc3(ad3 ad3Var, rc9 rc9Var, byte b) {
        this.a = b;
        this.b = ad3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ad3 ad3Var = this.b;
        switch (b) {
            case 0:
                ad3Var.Q();
                return;
            default:
                ad3Var.M();
                return;
        }
    }
}
