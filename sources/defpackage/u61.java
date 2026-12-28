package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u61 extends AnimatorListenerAdapter {
    public final byte a;
    public final v61 b;

    public u61(v61 v61Var, byte b) {
        this.a = b;
        this.b = v61Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v61 v61Var = this.b;
        switch (b) {
            case 0:
                v61Var.Q = false;
                v61Var.e.t(null, false, true);
                return;
            default:
                v61Var.a0 = 1.0f;
                v61Var.invalidate();
                return;
        }
    }
}
