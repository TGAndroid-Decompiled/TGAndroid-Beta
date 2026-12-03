package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final dd5 b;

    public bc5(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                dd5Var.K1.setVisibility(4);
                dd5Var.L1.setVisibility(4);
                dd5Var.J1.setVisibility(4);
                return;
            default:
                dd5Var.W1 = null;
                return;
        }
    }
}
