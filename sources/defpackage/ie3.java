package defpackage;

import android.animation.ValueAnimator;
public final class ie3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qe3 b;

    public ie3(qe3 qe3Var, kg9 kg9Var, byte b) {
        this.a = b;
        this.b = qe3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qe3 qe3Var = this.b;
        switch (b) {
            case 0:
                qe3Var.Q();
                return;
            default:
                qe3Var.M();
                return;
        }
    }
}
