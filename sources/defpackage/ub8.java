package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ub8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xb8 b;

    public ub8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                xb8Var.s1 = null;
                return;
            default:
                xb8Var.t1 = null;
                return;
        }
    }
}
