package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j61 extends AnimatorListenerAdapter {
    public final byte a;
    public final k61 b;

    public j61(k61 k61Var, byte b) {
        this.a = b;
        this.b = k61Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k61 k61Var = this.b;
        switch (b) {
            case 0:
                k61Var.Q = false;
                k61Var.e.t(null, false, true);
                return;
            default:
                k61Var.a0 = 1.0f;
                k61Var.invalidate();
                return;
        }
    }
}
