package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ht4 extends AnimatorListenerAdapter {
    public final byte a;
    public final nt4 b;

    public ht4(nt4 nt4Var, byte b) {
        this.a = b;
        this.b = nt4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nt4 nt4Var = this.b;
        switch (b) {
            case 0:
                nt4Var.a.c(false, true);
                return;
            default:
                nt4Var.z = null;
                return;
        }
    }
}
