package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class swc extends AnimatorListenerAdapter {
    public final j22 a;
    public final fxc b;
    public final twc c;

    public swc(twc twcVar, j22 j22Var, fxc fxcVar) {
        this.c = twcVar;
        this.a = j22Var;
        this.b = fxcVar;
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
            gl.u1(this.b);
        }
    }
}
