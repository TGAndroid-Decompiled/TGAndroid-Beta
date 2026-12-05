package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i2d extends AnimatorListenerAdapter {
    public final w22 a;
    public final vzc b;
    public final j2d c;

    public i2d(j2d j2dVar, w22 w22Var, vzc vzcVar) {
        this.c = j2dVar;
        this.a = w22Var;
        this.b = vzcVar;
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
            pl.v1(this.b);
        }
    }
}
