package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hr1 extends AnimatorListenerAdapter {
    public int a;
    public final boolean b;
    public final Runnable c;
    public final zv1 d;

    public hr1(zv1 zv1Var, boolean z, Runnable runnable) {
        this.d = zv1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        zv1 zv1Var = this.d;
        zv1Var.h6 = true;
        ((e) zv1Var).fragmentBeginToShow = true;
        zv1Var.za = null;
        if (this.b) {
            zv1Var.Oa = false;
        }
        aVar = ((e) zv1Var).actionBar;
        aVar.invalidate();
        zv1Var.n1.invalidate();
        bm.h3(new ep1(this, (byte) 5), 32L);
        this.c.run();
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = xw7.f(i).p(null, this.a, true);
    }
}
