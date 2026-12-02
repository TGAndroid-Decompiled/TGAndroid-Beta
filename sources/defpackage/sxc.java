package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sxc extends AnimatorListenerAdapter {
    public final w22 a;
    public final fyc b;
    public final txc c;

    public sxc(txc txcVar, w22 w22Var, fyc fycVar) {
        this.c = txcVar;
        this.a = w22Var;
        this.b = fycVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.c.a(false);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.a(true);
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            ol.u1(this.b);
        }
    }
}
