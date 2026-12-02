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
    public final as7 e;

    public gr1(uoa uoaVar, boolean z, int i, ona onaVar) {
        this.e = uoaVar;
        this.b = z;
        this.c = i;
        this.d = onaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        sc9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        as7 as7Var = this.e;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) as7Var;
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
                uoa uoaVar = (uoa) as7Var;
                int[] iArr = uoaVar.p1;
                ona[] onaVarArr = uoaVar.n0;
                uoaVar.r1 = false;
                if (z) {
                    int i3 = uoaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        mka.A(i3);
                    } else if (uoaVar.W(((ona) obj).F) >= 5) {
                        mka.E(uoaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < onaVarArr.length; i4++) {
                    ona onaVar = onaVarArr[i4];
                    if (onaVar != null && onaVar.h != null && (((i = onaVar.F) == 0 || uoa.j0(i)) && (adapter = onaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            uoaVar.w1[0].g(false);
                        }
                        if (z) {
                            onaVarArr[i4].x.x1(iArr[i2]);
                            onaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                ol.W3(onaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        onaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (uoaVar.s >= 0) {
                    for (int i5 = 0; i5 < onaVarArr.length; i5++) {
                        ona onaVar2 = onaVarArr[i5];
                        if (onaVar2.F == uoaVar.s1) {
                            if (z && (m = onaVar2.r.m(uoaVar.s)) != null) {
                                uoaVar.w = m.getTop();
                            }
                            ona onaVar3 = onaVarArr[i5];
                            onaVar3.x.g1(uoaVar.s, (-onaVar3.h.getPaddingTop()) + uoaVar.w);
                        }
                    }
                } else {
                    uoaVar.e1();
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
                this.c = es7.f(i).p(null, this.c, true);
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
