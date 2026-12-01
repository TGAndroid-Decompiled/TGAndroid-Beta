package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rv9 extends AnimatorListenerAdapter {
    public final byte a;
    public final xv9 b;

    public rv9(xv9 xv9Var, byte b) {
        this.a = b;
        this.b = xv9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xv9 xv9Var = this.b;
        switch (b) {
            case 0:
                xv9Var.Y = null;
                return;
            case 1:
                xv9Var.V = null;
                return;
            default:
                xv9Var.p0 = null;
                return;
        }
    }
}
