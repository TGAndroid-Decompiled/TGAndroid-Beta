package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jzc extends AnimatorListenerAdapter {
    public final w22 a;
    public final vzc b;
    public final kzc c;

    public jzc(kzc kzcVar, w22 w22Var, vzc vzcVar) {
        this.c = kzcVar;
        this.a = w22Var;
        this.b = vzcVar;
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
            pl.v1(this.b);
        }
    }
}
