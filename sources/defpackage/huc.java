package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class huc extends AnimatorListenerAdapter {
    public final s12 a;
    public final uuc b;
    public final iuc c;

    public huc(iuc iucVar, s12 s12Var, uuc uucVar) {
        this.c = iucVar;
        this.a = s12Var;
        this.b = uucVar;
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
