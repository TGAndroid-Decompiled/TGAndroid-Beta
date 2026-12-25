package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f66 extends AnimatorListenerAdapter {
    public final byte a;
    public final g66 b;

    public f66(g66 g66Var, byte b) {
        this.a = b;
        this.b = g66Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g66 g66Var = this.b;
        switch (b) {
            case 0:
                g66Var.e.W1 = null;
                g66Var.requestLayout();
                return;
            default:
                g66Var.e.W1 = null;
                g66Var.a = false;
                return;
        }
    }
}
