package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ki5 extends AnimatorListenerAdapter {
    public final byte a;
    public final oi5 b;

    public ki5(oi5 oi5Var, byte b) {
        this.a = b;
        this.b = oi5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oi5 oi5Var = this.b;
        switch (b) {
            case 0:
                oi5Var.d = null;
                ub5 ub5Var = new ub5(this, (byte) 8);
                oi5Var.e = ub5Var;
                hl.e3(ub5Var, oi5Var.w);
                return;
            default:
                oi5Var.setVisibility(4);
                oi5Var.c = null;
                oi5Var.d = null;
                return;
        }
    }
}
