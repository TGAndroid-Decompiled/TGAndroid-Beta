package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sxc extends AnimatorListenerAdapter {
    public final x22 a;
    public final fyc b;
    public final txc c;

    public sxc(txc txcVar, x22 x22Var, fyc fycVar) {
        this.c = txcVar;
        this.a = x22Var;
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
            pl.v1(this.b);
        }
    }
}
