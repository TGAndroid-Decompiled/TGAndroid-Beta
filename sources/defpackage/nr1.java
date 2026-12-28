package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class nr1 extends AnimatorListenerAdapter {
    public int a;
    public final boolean b;
    public final Runnable c;
    public final yv1 d;

    public nr1(yv1 yv1Var, boolean z, Runnable runnable) {
        this.d = yv1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        yv1 yv1Var = this.d;
        yv1Var.l6 = true;
        ((e) yv1Var).fragmentBeginToShow = true;
        yv1Var.Ea = null;
        if (this.b) {
            yv1Var.Ta = false;
        }
        aVar = ((e) yv1Var).actionBar;
        aVar.invalidate();
        yv1Var.q1.invalidate();
        nm.i3(new ep1(this, (byte) 6), 32L);
        this.c.run();
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = yv7.f(i).p(null, this.a, true);
    }
}
