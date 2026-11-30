package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class svc extends AnimatorListenerAdapter {
    public final s12 a;
    public final ewc b;
    public final tvc c;

    public svc(tvc tvcVar, s12 s12Var, ewc ewcVar) {
        this.c = tvcVar;
        this.a = s12Var;
        this.b = ewcVar;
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
            hl.u1(this.b);
        }
    }
}
