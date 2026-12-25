package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dt1 extends AnimatorListenerAdapter {
    public int a;
    public final boolean b;
    public final Runnable c;
    public final wx1 d;

    public dt1(wx1 wx1Var, boolean z, Runnable runnable) {
        this.d = wx1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        wx1 wx1Var = this.d;
        wx1Var.k6 = true;
        ((e) wx1Var).fragmentBeginToShow = true;
        wx1Var.Da = null;
        if (this.b) {
            wx1Var.Sa = false;
        }
        aVar = ((e) wx1Var).actionBar;
        aVar.invalidate();
        wx1Var.q1.invalidate();
        cn.h3(new xq1(this, (byte) 6), 32L);
        this.c.run();
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = v28.f(i).p(null, this.a, true);
    }
}
