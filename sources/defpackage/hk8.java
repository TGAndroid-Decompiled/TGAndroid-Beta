package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hk8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ik8 b;

    public hk8(ik8 ik8Var, byte b) {
        this.a = b;
        this.b = ik8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ik8 ik8Var = this.b;
        switch (b) {
            case 0:
                ik8Var.a.n.setVisibility(8);
                return;
            default:
                ik8Var.a.h.setVisibility(8);
                return;
        }
    }
}
