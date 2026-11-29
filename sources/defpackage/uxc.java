package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uxc extends AnimatorListenerAdapter {
    public final o22 a;
    public final evc b;
    public final vxc c;

    public uxc(vxc vxcVar, o22 o22Var, evc evcVar) {
        this.c = vxcVar;
        this.a = o22Var;
        this.b = evcVar;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.c.b();
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.c.b();
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        if (this.a != null) {
            hm.t1(this.b);
        }
    }
}
