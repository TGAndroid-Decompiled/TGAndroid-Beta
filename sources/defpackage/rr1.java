package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class rr1 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final boolean b;
    public int c;
    public final Object d;
    public final zu7 e;

    public rr1(kra kraVar, boolean z, int i, eqa eqaVar) {
        this.e = kraVar;
        this.b = z;
        this.c = i;
        this.d = eqaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        mf9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        zu7 zu7Var = this.e;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) zu7Var;
                kw1Var.g6 = true;
                ((e) kw1Var).fragmentBeginToShow = true;
                kw1Var.ua = null;
                if (z) {
                    kw1Var.Ja = false;
                }
                aVar = ((e) kw1Var).actionBar;
                aVar.invalidate();
                kw1Var.m1.invalidate();
                bm.g3(new wj1(this, (byte) 7), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                kra kraVar = (kra) zu7Var;
                int[] iArr = kraVar.p1;
                eqa[] eqaVarArr = kraVar.n0;
                kraVar.r1 = false;
                if (z) {
                    int i3 = kraVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        bna.A(i3);
                    } else if (kraVar.Y(((eqa) obj).F) >= 5) {
                        bna.E(kraVar.t1);
                    }
                }
                for (int i4 = 0; i4 < eqaVarArr.length; i4++) {
                    eqa eqaVar = eqaVarArr[i4];
                    if (eqaVar != null && eqaVar.h != null && (((i = eqaVar.F) == 0 || kra.m0(i)) && (adapter = eqaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            kraVar.w1[0].g(false);
                        }
                        if (z) {
                            eqaVarArr[i4].x.x1(iArr[i2]);
                            eqaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                bm.Y3(eqaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        eqaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (kraVar.s >= 0) {
                    for (int i5 = 0; i5 < eqaVarArr.length; i5++) {
                        eqa eqaVar2 = eqaVarArr[i5];
                        if (eqaVar2.F == kraVar.s1) {
                            if (z && (m = eqaVar2.r.m(kraVar.s)) != null) {
                                kraVar.w = m.getTop();
                            }
                            eqa eqaVar3 = eqaVarArr[i5];
                            eqaVar3.x.g1(kraVar.s, (-eqaVar3.h.getPaddingTop()) + kraVar.w);
                        }
                    }
                } else {
                    kraVar.i1();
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
                i = ((e) ((kw1) this.e)).currentAccount;
                this.c = dv7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public rr1(kw1 kw1Var, boolean z, Runnable runnable) {
        this.e = kw1Var;
        this.b = z;
        this.d = runnable;
    }
}
