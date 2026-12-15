package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class nr1 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final boolean b;
    public int c;
    public final Object d;
    public final nv7 e;

    public nr1(qsa qsaVar, boolean z, int i, kra kraVar) {
        this.e = qsaVar;
        this.b = z;
        this.c = i;
        this.d = kraVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        ig9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        nv7 nv7Var = this.e;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) nv7Var;
                gw1Var.g6 = true;
                ((e) gw1Var).fragmentBeginToShow = true;
                gw1Var.xa = null;
                if (z) {
                    gw1Var.Ma = false;
                }
                aVar = ((e) gw1Var).actionBar;
                aVar.invalidate();
                gw1Var.m1.invalidate();
                bm.g3(new hp1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                qsa qsaVar = (qsa) nv7Var;
                int[] iArr = qsaVar.p1;
                kra[] kraVarArr = qsaVar.n0;
                qsaVar.r1 = false;
                if (z) {
                    int i3 = qsaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        goa.A(i3);
                    } else if (qsaVar.Y(((kra) obj).F) >= 5) {
                        goa.E(qsaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < kraVarArr.length; i4++) {
                    kra kraVar = kraVarArr[i4];
                    if (kraVar != null && kraVar.h != null && (((i = kraVar.F) == 0 || qsa.m0(i)) && (adapter = kraVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            qsaVar.w1[0].g(false);
                        }
                        if (z) {
                            kraVarArr[i4].x.x1(iArr[i2]);
                            kraVarArr[i4].h.d0();
                            if (adapter.b() == b2) {
                                bm.Y3(kraVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        kraVarArr[i4].n.setVisibility(8);
                    }
                }
                if (qsaVar.s >= 0) {
                    for (int i5 = 0; i5 < kraVarArr.length; i5++) {
                        kra kraVar2 = kraVarArr[i5];
                        if (kraVar2.F == qsaVar.s1) {
                            if (z && (m = kraVar2.r.m(qsaVar.s)) != null) {
                                qsaVar.w = m.getTop();
                            }
                            kra kraVar3 = kraVarArr[i5];
                            kraVar3.x.g1(qsaVar.s, (-kraVar3.h.getPaddingTop()) + qsaVar.w);
                        }
                    }
                } else {
                    qsaVar.i1();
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
                i = ((e) ((gw1) this.e)).currentAccount;
                this.c = rv7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public nr1(gw1 gw1Var, boolean z, Runnable runnable) {
        this.e = gw1Var;
        this.b = z;
        this.d = runnable;
    }
}
