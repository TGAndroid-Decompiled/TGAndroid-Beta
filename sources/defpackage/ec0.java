package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ec0 extends AnimatorListenerAdapter {
    public final byte a;
    public final rc0 b;

    public ec0(rc0 rc0Var, byte b) {
        this.a = b;
        this.b = rc0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        rc0 rc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rc0Var.f = false;
                return;
            default:
                if (rc0Var.G) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                rc0Var.n0(false, f);
                rc0Var.G = false;
                return;
        }
    }
}
