package defpackage;

import android.animation.ValueAnimator;
public final class lh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final th3 b;

    public lh3(th3 th3Var, vp9 vp9Var, byte b) {
        this.a = b;
        this.b = th3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        th3 th3Var = this.b;
        switch (b) {
            case 0:
                th3Var.Q();
                return;
            default:
                th3Var.M();
                return;
        }
    }
}
