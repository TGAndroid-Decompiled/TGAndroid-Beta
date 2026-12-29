package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class svf extends AnimatorListenerAdapter {
    public final w22 a;
    public final btf b;
    public final tvf c;

    public svf(tvf tvfVar, w22 w22Var, btf btfVar) {
        this.c = tvfVar;
        this.a = w22Var;
        this.b = btfVar;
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
            nm.x1(this.b);
        }
    }
}
