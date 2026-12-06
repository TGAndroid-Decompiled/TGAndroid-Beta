package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final td5 b;

    public rc5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        td5 td5Var = this.b;
        switch (b) {
            case 0:
                td5Var.K1.setVisibility(4);
                td5Var.L1.setVisibility(4);
                td5Var.J1.setVisibility(4);
                return;
            default:
                td5Var.W1 = null;
                return;
        }
    }
}
