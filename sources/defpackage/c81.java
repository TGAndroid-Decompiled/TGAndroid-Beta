package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c81 extends AnimatorListenerAdapter {
    public final byte a;
    public final d81 b;

    public c81(d81 d81Var, byte b) {
        this.a = b;
        this.b = d81Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d81 d81Var = this.b;
        switch (b) {
            case 0:
                d81Var.Q = false;
                d81Var.e.t(null, false, true);
                return;
            default:
                d81Var.a0 = 1.0f;
                d81Var.invalidate();
                return;
        }
    }
}
