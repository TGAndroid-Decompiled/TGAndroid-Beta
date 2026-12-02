package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fx5 extends AnimatorListenerAdapter {
    public final byte a;
    public final gx5 b;

    public fx5(gx5 gx5Var, byte b) {
        this.a = b;
        this.b = gx5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gx5 gx5Var = this.b;
        switch (b) {
            case 0:
                gx5Var.e.T1 = null;
                gx5Var.requestLayout();
                return;
            default:
                gx5Var.e.T1 = null;
                gx5Var.a = false;
                return;
        }
    }
}
