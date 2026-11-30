package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class of8 extends AnimatorListenerAdapter {
    public final byte a;
    public final pf8 b;

    public of8(pf8 pf8Var, byte b) {
        this.a = b;
        this.b = pf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pf8 pf8Var = this.b;
        switch (b) {
            case 0:
                pf8Var.a.n.setVisibility(8);
                return;
            default:
                pf8Var.a.h.setVisibility(8);
                return;
        }
    }
}
