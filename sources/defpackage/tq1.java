package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class tq1 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final boolean b;
    public int c;
    public final Object d;
    public final gr7 e;

    public tq1(coa coaVar, boolean z, int i, wma wmaVar) {
        this.e = coaVar;
        this.b = z;
        this.c = i;
        this.d = wmaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        yb9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        gr7 gr7Var = this.e;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) gr7Var;
                ov1Var.g6 = true;
                ((e) ov1Var).fragmentBeginToShow = true;
                ov1Var.ua = null;
                if (z) {
                    ov1Var.Ja = false;
                }
                aVar = ((e) ov1Var).actionBar;
                aVar.invalidate();
                ov1Var.m1.invalidate();
                gl.e3(new no1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                coa coaVar = (coa) gr7Var;
                int[] iArr = coaVar.p1;
                wma[] wmaVarArr = coaVar.n0;
                coaVar.r1 = false;
                if (z) {
                    int i3 = coaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        sja.A(i3);
                    } else if (coaVar.W(((wma) obj).F) >= 5) {
                        sja.E(coaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < wmaVarArr.length; i4++) {
                    wma wmaVar = wmaVarArr[i4];
                    if (wmaVar != null && wmaVar.h != null && (((i = wmaVar.F) == 0 || coa.j0(i)) && (adapter = wmaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            coaVar.w1[0].g(false);
                        }
                        if (z) {
                            wmaVarArr[i4].x.x1(iArr[i2]);
                            wmaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                gl.W3(wmaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        wmaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (coaVar.s >= 0) {
                    for (int i5 = 0; i5 < wmaVarArr.length; i5++) {
                        wma wmaVar2 = wmaVarArr[i5];
                        if (wmaVar2.F == coaVar.s1) {
                            if (z && (m = wmaVar2.r.m(coaVar.s)) != null) {
                                coaVar.w = m.getTop();
                            }
                            wma wmaVar3 = wmaVarArr[i5];
                            wmaVar3.x.g1(coaVar.s, (-wmaVar3.h.getPaddingTop()) + coaVar.w);
                        }
                    }
                } else {
                    coaVar.e1();
                }
                super.onAnimationEnd(animator);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        int i;
        switch (this.a) {
            case 0:
                super.onAnimationStart(animator);
                i = ((e) ((ov1) this.e)).currentAccount;
                this.c = kr7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public tq1(ov1 ov1Var, boolean z, Runnable runnable) {
        this.e = ov1Var;
        this.b = z;
        this.d = runnable;
    }
}
