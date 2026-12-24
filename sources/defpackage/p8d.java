package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p8d extends AnimatorListenerAdapter {
    public final u22 a;
    public final y5d b;
    public final q8d c;

    public p8d(q8d q8dVar, u22 u22Var, y5d y5dVar) {
        this.c = q8dVar;
        this.a = u22Var;
        this.b = y5dVar;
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
            bm.x1(this.b);
        }
    }
}
