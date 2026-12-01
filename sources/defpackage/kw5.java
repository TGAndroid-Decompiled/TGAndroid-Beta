package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kw5 extends AnimatorListenerAdapter {
    public final byte a;
    public final lw5 b;

    public kw5(lw5 lw5Var, byte b) {
        this.a = b;
        this.b = lw5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lw5 lw5Var = this.b;
        switch (b) {
            case 0:
                lw5Var.e.T1 = null;
                lw5Var.requestLayout();
                return;
            default:
                lw5Var.e.T1 = null;
                lw5Var.a = false;
                return;
        }
    }
}
