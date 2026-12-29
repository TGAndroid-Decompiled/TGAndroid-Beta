package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v61 extends AnimatorListenerAdapter {
    public final byte a;
    public final w61 b;

    public v61(w61 w61Var, byte b) {
        this.a = b;
        this.b = w61Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w61 w61Var = this.b;
        switch (b) {
            case 0:
                w61Var.Q = false;
                w61Var.e.t(null, false, true);
                return;
            default:
                w61Var.a0 = 1.0f;
                w61Var.invalidate();
                return;
        }
    }
}
