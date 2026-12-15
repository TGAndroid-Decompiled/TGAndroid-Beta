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
    public final kv7 e;

    public nr1(nsa nsaVar, boolean z, int i, gra graVar) {
        this.e = nsaVar;
        this.b = z;
        this.c = i;
        this.d = graVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        fg9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        kv7 kv7Var = this.e;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) kv7Var;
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
                nsa nsaVar = (nsa) kv7Var;
                int[] iArr = nsaVar.p1;
                gra[] graVarArr = nsaVar.n0;
                nsaVar.r1 = false;
                if (z) {
                    int i3 = nsaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        doa.A(i3);
                    } else if (nsaVar.Y(((gra) obj).F) >= 5) {
                        doa.E(nsaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < graVarArr.length; i4++) {
                    gra graVar = graVarArr[i4];
                    if (graVar != null && graVar.h != null && (((i = graVar.F) == 0 || nsa.m0(i)) && (adapter = graVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            nsaVar.w1[0].g(false);
                        }
                        if (z) {
                            graVarArr[i4].x.x1(iArr[i2]);
                            graVarArr[i4].h.d0();
                            if (adapter.b() == b2) {
                                bm.Y3(graVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        graVarArr[i4].n.setVisibility(8);
                    }
                }
                if (nsaVar.s >= 0) {
                    for (int i5 = 0; i5 < graVarArr.length; i5++) {
                        gra graVar2 = graVarArr[i5];
                        if (graVar2.F == nsaVar.s1) {
                            if (z && (m = graVar2.r.m(nsaVar.s)) != null) {
                                nsaVar.w = m.getTop();
                            }
                            gra graVar3 = graVarArr[i5];
                            graVar3.x.g1(nsaVar.s, (-graVar3.h.getPaddingTop()) + nsaVar.w);
                        }
                    }
                } else {
                    nsaVar.i1();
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
                this.c = ov7.f(i).p(null, this.c, true);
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
