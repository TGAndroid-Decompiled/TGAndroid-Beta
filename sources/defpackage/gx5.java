package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gx5 extends AnimatorListenerAdapter {
    public final byte a;
    public final hx5 b;

    public gx5(hx5 hx5Var, byte b) {
        this.a = b;
        this.b = hx5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hx5 hx5Var = this.b;
        switch (b) {
            case 0:
                hx5Var.e.T1 = null;
                hx5Var.requestLayout();
                return;
            default:
                hx5Var.e.T1 = null;
                hx5Var.a = false;
                return;
        }
    }
}
