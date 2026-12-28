package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ed0 extends AnimatorListenerAdapter {
    public final byte a;
    public final qd0 b;

    public ed0(qd0 qd0Var, byte b) {
        this.a = b;
        this.b = qd0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        qd0 qd0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                qd0Var.f = false;
                return;
            default:
                if (qd0Var.J) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                qd0Var.x0(false, f);
                qd0Var.J = false;
                return;
        }
    }
}
