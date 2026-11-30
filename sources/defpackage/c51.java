package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c51 extends AnimatorListenerAdapter {
    public final byte a;
    public final d51 b;

    public c51(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                d51Var.N = false;
                d51Var.e.t(null, false, true);
                return;
            default:
                d51Var.U = 1.0f;
                d51Var.invalidate();
                return;
        }
    }
}
