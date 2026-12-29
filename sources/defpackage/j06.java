package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j06 extends AnimatorListenerAdapter {
    public final byte a;
    public final k06 b;

    public j06(k06 k06Var, byte b) {
        this.a = b;
        this.b = k06Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k06 k06Var = this.b;
        switch (b) {
            case 0:
                k06Var.e.W1 = null;
                k06Var.requestLayout();
                return;
            default:
                k06Var.e.W1 = null;
                k06Var.a = false;
                return;
        }
    }
}
