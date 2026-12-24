package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i66 extends AnimatorListenerAdapter {
    public final byte a;
    public final j66 b;

    public i66(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                j66Var.e.W1 = null;
                j66Var.requestLayout();
                return;
            default:
                j66Var.e.W1 = null;
                j66Var.a = false;
                return;
        }
    }
}
