package defpackage;

import android.animation.ValueAnimator;
public final class je3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final re3 b;

    public je3(re3 re3Var, ci9 ci9Var, byte b) {
        this.a = b;
        this.b = re3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        re3 re3Var = this.b;
        switch (b) {
            case 0:
                re3Var.Q();
                return;
            default:
                re3Var.M();
                return;
        }
    }
}
