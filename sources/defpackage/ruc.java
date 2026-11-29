package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ruc extends AnimatorListenerAdapter {
    public final o22 a;
    public final evc b;
    public final suc c;

    public ruc(suc sucVar, o22 o22Var, evc evcVar) {
        this.c = sucVar;
        this.a = o22Var;
        this.b = evcVar;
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
            hm.t1(this.b);
        }
    }
}
