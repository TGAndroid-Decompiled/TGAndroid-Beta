package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class mr1 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final boolean b;
    public int c;
    public final Object d;
    public final ut7 e;

    public mr1(oqa oqaVar, boolean z, int i, jpa jpaVar) {
        this.e = oqaVar;
        this.b = z;
        this.c = i;
        this.d = jpaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        ie9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        ut7 ut7Var = this.e;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) ut7Var;
                gw1Var.g6 = true;
                ((e) gw1Var).fragmentBeginToShow = true;
                gw1Var.ua = null;
                if (z) {
                    gw1Var.Ja = false;
                }
                aVar = ((e) gw1Var).actionBar;
                aVar.invalidate();
                gw1Var.m1.invalidate();
                ul.f3(new hp1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                oqa oqaVar = (oqa) ut7Var;
                int[] iArr = oqaVar.p1;
                jpa[] jpaVarArr = oqaVar.n0;
                oqaVar.r1 = false;
                if (z) {
                    int i3 = oqaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        fma.A(i3);
                    } else if (oqaVar.Y(((jpa) obj).F) >= 5) {
                        fma.E(oqaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < jpaVarArr.length; i4++) {
                    jpa jpaVar = jpaVarArr[i4];
                    if (jpaVar != null && jpaVar.h != null && (((i = jpaVar.F) == 0 || oqa.m0(i)) && (adapter = jpaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            oqaVar.w1[0].g(false);
                        }
                        if (z) {
                            jpaVarArr[i4].x.x1(iArr[i2]);
                            jpaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                ul.X3(jpaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        jpaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (oqaVar.s >= 0) {
                    for (int i5 = 0; i5 < jpaVarArr.length; i5++) {
                        jpa jpaVar2 = jpaVarArr[i5];
                        if (jpaVar2.F == oqaVar.s1) {
                            if (z && (m = jpaVar2.r.m(oqaVar.s)) != null) {
                                oqaVar.w = m.getTop();
                            }
                            jpa jpaVar3 = jpaVarArr[i5];
                            jpaVar3.x.g1(oqaVar.s, (-jpaVar3.h.getPaddingTop()) + oqaVar.w);
                        }
                    }
                } else {
                    oqaVar.i1();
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
                this.c = yt7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public mr1(gw1 gw1Var, boolean z, Runnable runnable) {
        this.e = gw1Var;
        this.b = z;
        this.d = runnable;
    }
}
