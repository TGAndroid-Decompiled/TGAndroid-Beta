package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ft1 extends AnimatorListenerAdapter {
    public int a;
    public final boolean b;
    public final Runnable c;
    public final yx1 d;

    public ft1(yx1 yx1Var, boolean z, Runnable runnable) {
        this.d = yx1Var;
        this.b = z;
        this.c = runnable;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        yx1 yx1Var = this.d;
        yx1Var.k6 = true;
        ((e) yx1Var).fragmentBeginToShow = true;
        yx1Var.Da = null;
        if (this.b) {
            yx1Var.Sa = false;
        }
        aVar = ((e) yx1Var).actionBar;
        aVar.invalidate();
        yx1Var.q1.invalidate();
        cn.h3(new zq1(this, (byte) 6), 32L);
        this.c.run();
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        int i;
        super.onAnimationStart(animator);
        i = ((e) this.d).currentAccount;
        this.a = j38.f(i).p(null, this.a, true);
    }
}
