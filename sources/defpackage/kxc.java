package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kxc extends AnimatorListenerAdapter {
    public final s12 a;
    public final uuc b;
    public final lxc c;

    public kxc(lxc lxcVar, s12 s12Var, uuc uucVar) {
        this.c = lxcVar;
        this.a = s12Var;
        this.b = uucVar;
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
