package defpackage;

import android.animation.ValueAnimator;
public final class dh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lh3 b;

    public dh3(lh3 lh3Var, pp9 pp9Var, byte b) {
        this.a = b;
        this.b = lh3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lh3 lh3Var = this.b;
        switch (b) {
            case 0:
                lh3Var.Q();
                return;
            default:
                lh3Var.M();
                return;
        }
    }
}
