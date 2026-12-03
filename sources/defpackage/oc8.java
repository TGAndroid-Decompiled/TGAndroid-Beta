package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final rc8 b;

    public oc8(rc8 rc8Var, byte b) {
        this.a = b;
        this.b = rc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rc8 rc8Var = this.b;
        switch (b) {
            case 0:
                rc8Var.s1 = null;
                return;
            default:
                rc8Var.t1 = null;
                return;
        }
    }
}
