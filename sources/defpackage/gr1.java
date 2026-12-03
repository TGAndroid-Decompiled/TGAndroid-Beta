package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gr1 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final boolean b;
    public int c;
    public final Object d;
    public final zr7 e;

    public gr1(toa toaVar, boolean z, int i, nna nnaVar) {
        this.e = toaVar;
        this.b = z;
        this.c = i;
        this.d = nnaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        rc9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        zr7 zr7Var = this.e;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) zr7Var;
                bw1Var.g6 = true;
                ((e) bw1Var).fragmentBeginToShow = true;
                bw1Var.ua = null;
                if (z) {
                    bw1Var.Ja = false;
                }
                aVar = ((e) bw1Var).actionBar;
                aVar.invalidate();
                bw1Var.m1.invalidate();
                ol.e3(new ap1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                toa toaVar = (toa) zr7Var;
                int[] iArr = toaVar.p1;
                nna[] nnaVarArr = toaVar.n0;
                toaVar.r1 = false;
                if (z) {
                    int i3 = toaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        lka.A(i3);
                    } else if (toaVar.W(((nna) obj).F) >= 5) {
                        lka.E(toaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < nnaVarArr.length; i4++) {
                    nna nnaVar = nnaVarArr[i4];
                    if (nnaVar != null && nnaVar.h != null && (((i = nnaVar.F) == 0 || toa.j0(i)) && (adapter = nnaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            toaVar.w1[0].g(false);
                        }
                        if (z) {
                            nnaVarArr[i4].x.x1(iArr[i2]);
                            nnaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                ol.W3(nnaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        nnaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (toaVar.s >= 0) {
                    for (int i5 = 0; i5 < nnaVarArr.length; i5++) {
                        nna nnaVar2 = nnaVarArr[i5];
                        if (nnaVar2.F == toaVar.s1) {
                            if (z && (m = nnaVar2.r.m(toaVar.s)) != null) {
                                toaVar.w = m.getTop();
                            }
                            nna nnaVar3 = nnaVarArr[i5];
                            nnaVar3.x.g1(toaVar.s, (-nnaVar3.h.getPaddingTop()) + toaVar.w);
                        }
                    }
                } else {
                    toaVar.e1();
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
                i = ((e) ((bw1) this.e)).currentAccount;
                this.c = ds7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public gr1(bw1 bw1Var, boolean z, Runnable runnable) {
        this.e = bw1Var;
        this.b = z;
        this.d = runnable;
    }
}
