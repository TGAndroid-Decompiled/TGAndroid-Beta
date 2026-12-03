package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hw9 extends AnimatorListenerAdapter {
    public final byte a;
    public final nw9 b;

    public hw9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.Y = null;
                return;
            case 1:
                nw9Var.V = null;
                return;
            default:
                nw9Var.p0 = null;
                return;
        }
    }
}
