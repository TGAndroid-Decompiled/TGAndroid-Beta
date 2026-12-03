package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fd5 b;

    public dc5(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                fd5Var.K1.setVisibility(4);
                fd5Var.L1.setVisibility(4);
                fd5Var.J1.setVisibility(4);
                return;
            default:
                fd5Var.W1 = null;
                return;
        }
    }
}
