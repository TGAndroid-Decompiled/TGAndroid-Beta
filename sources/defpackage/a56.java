package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a56 extends AnimatorListenerAdapter {
    public final byte a;
    public final b56 b;

    public a56(b56 b56Var, byte b) {
        this.a = b;
        this.b = b56Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b56 b56Var = this.b;
        switch (b) {
            case 0:
                b56Var.e.W1 = null;
                b56Var.requestLayout();
                return;
            default:
                b56Var.e.W1 = null;
                b56Var.a = false;
                return;
        }
    }
}
