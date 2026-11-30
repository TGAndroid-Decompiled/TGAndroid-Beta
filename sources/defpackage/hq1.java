package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hq1 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final boolean b;
    public int c;
    public final Object d;
    public final ap7 e;

    public hq1(sla slaVar, boolean z, int i, nka nkaVar) {
        this.e = slaVar;
        this.b = z;
        this.c = i;
        this.d = nkaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        r99 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        ap7 ap7Var = this.e;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) ap7Var;
                cv1Var.g6 = true;
                ((e) cv1Var).fragmentBeginToShow = true;
                cv1Var.ta = null;
                if (z) {
                    cv1Var.Ia = false;
                }
                aVar = ((e) cv1Var).actionBar;
                aVar.invalidate();
                cv1Var.m1.invalidate();
                gl.e3(new io1(this, (byte) 3), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                sla slaVar = (sla) ap7Var;
                int[] iArr = slaVar.p1;
                nka[] nkaVarArr = slaVar.n0;
                slaVar.r1 = false;
                if (z) {
                    int i3 = slaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        kha.A(i3);
                    } else if (slaVar.W(((nka) obj).F) >= 5) {
                        kha.E(slaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < nkaVarArr.length; i4++) {
                    nka nkaVar = nkaVarArr[i4];
                    if (nkaVar != null && nkaVar.h != null && (((i = nkaVar.F) == 0 || sla.j0(i)) && (adapter = nkaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            slaVar.w1[0].g(false);
                        }
                        if (z) {
                            nkaVarArr[i4].x.x1(iArr[i2]);
                            nkaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                gl.W3(nkaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        nkaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (slaVar.s >= 0) {
                    for (int i5 = 0; i5 < nkaVarArr.length; i5++) {
                        nka nkaVar2 = nkaVarArr[i5];
                        if (nkaVar2.F == slaVar.s1) {
                            if (z && (m = nkaVar2.r.m(slaVar.s)) != null) {
                                slaVar.w = m.getTop();
                            }
                            nka nkaVar3 = nkaVarArr[i5];
                            nkaVar3.x.g1(slaVar.s, (-nkaVar3.h.getPaddingTop()) + slaVar.w);
                        }
                    }
                } else {
                    slaVar.e1();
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
                i = ((e) ((cv1) this.e)).currentAccount;
                this.c = ep7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public hq1(cv1 cv1Var, boolean z, Runnable runnable) {
        this.e = cv1Var;
        this.b = z;
        this.d = runnable;
    }
}
