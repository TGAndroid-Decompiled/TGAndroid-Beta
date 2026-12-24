package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i06 extends AnimatorListenerAdapter {
    public final byte a;
    public final j06 b;

    public i06(j06 j06Var, byte b) {
        this.a = b;
        this.b = j06Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j06 j06Var = this.b;
        switch (b) {
            case 0:
                j06Var.e.T1 = null;
                j06Var.requestLayout();
                return;
            default:
                j06Var.e.T1 = null;
                j06Var.a = false;
                return;
        }
    }
}
