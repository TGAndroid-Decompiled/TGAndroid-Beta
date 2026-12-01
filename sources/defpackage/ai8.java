package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ai8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bi8 b;

    public ai8(bi8 bi8Var, byte b) {
        this.a = b;
        this.b = bi8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bi8 bi8Var = this.b;
        switch (b) {
            case 0:
                bi8Var.a.n.setVisibility(8);
                return;
            default:
                bi8Var.a.h.setVisibility(8);
                return;
        }
    }
}
