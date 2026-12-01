package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a0d extends AnimatorListenerAdapter {
    public final j22 a;
    public final jxc b;
    public final b0d c;

    public a0d(b0d b0dVar, j22 j22Var, jxc jxcVar) {
        this.c = b0dVar;
        this.a = j22Var;
        this.b = jxcVar;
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
            gl.u1(this.b);
        }
    }
}
