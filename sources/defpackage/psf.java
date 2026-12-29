package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class psf extends AnimatorListenerAdapter {
    public final w22 a;
    public final btf b;
    public final qsf c;

    public psf(qsf qsfVar, w22 w22Var, btf btfVar) {
        this.c = qsfVar;
        this.a = w22Var;
        this.b = btfVar;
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
            nm.x1(this.b);
        }
    }
}
