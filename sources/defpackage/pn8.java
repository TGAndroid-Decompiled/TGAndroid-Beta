package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pn8 extends AnimatorListenerAdapter {
    public final byte a;
    public final qn8 b;

    public pn8(qn8 qn8Var, byte b) {
        this.a = b;
        this.b = qn8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qn8 qn8Var = this.b;
        switch (b) {
            case 0:
                qn8Var.a.n.setVisibility(8);
                return;
            default:
                qn8Var.a.h.setVisibility(8);
                return;
        }
    }
}
