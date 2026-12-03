package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rxc extends AnimatorListenerAdapter {
    public final w22 a;
    public final eyc b;
    public final sxc c;

    public rxc(sxc sxcVar, w22 w22Var, eyc eycVar) {
        this.c = sxcVar;
        this.a = w22Var;
        this.b = eycVar;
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
