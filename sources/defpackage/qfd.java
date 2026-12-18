package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qfd extends AnimatorListenerAdapter {
    public final d42 a;
    public final add b;
    public final rfd c;

    public qfd(rfd rfdVar, d42 d42Var, add addVar) {
        this.c = rfdVar;
        this.a = d42Var;
        this.b = addVar;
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
            cm.w1(this.b);
        }
    }
}
