package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vof extends AnimatorListenerAdapter {
    public final v22 a;
    public final hpf b;
    public final wof c;

    public vof(wof wofVar, v22 v22Var, hpf hpfVar) {
        this.c = wofVar;
        this.a = v22Var;
        this.b = hpfVar;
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
