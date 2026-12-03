package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hr1 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final boolean b;
    public int c;
    public final Object d;
    public final as7 e;

    public hr1(uoa uoaVar, boolean z, int i, pna pnaVar) {
        this.e = uoaVar;
        this.b = z;
        this.c = i;
        this.d = pnaVar;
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
                cw1 cw1Var = (cw1) as7Var;
                cw1Var.g6 = true;
                ((e) cw1Var).fragmentBeginToShow = true;
                cw1Var.ua = null;
                if (z) {
                    cw1Var.Ja = false;
                }
                aVar = ((e) cw1Var).actionBar;
                aVar.invalidate();
                cw1Var.m1.invalidate();
                pl.f3(new cp1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                uoa uoaVar = (uoa) as7Var;
                int[] iArr = uoaVar.p1;
                pna[] pnaVarArr = uoaVar.n0;
                uoaVar.r1 = false;
                if (z) {
                    int i3 = uoaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        mka.A(i3);
                    } else if (uoaVar.Y(((pna) obj).F) >= 5) {
                        mka.E(uoaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < pnaVarArr.length; i4++) {
                    pna pnaVar = pnaVarArr[i4];
                    if (pnaVar != null && pnaVar.h != null && (((i = pnaVar.F) == 0 || uoa.m0(i)) && (adapter = pnaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            uoaVar.w1[0].g(false);
                        }
                        if (z) {
                            pnaVarArr[i4].x.x1(iArr[i2]);
                            pnaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                pl.X3(pnaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        pnaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (uoaVar.s >= 0) {
                    for (int i5 = 0; i5 < pnaVarArr.length; i5++) {
                        pna pnaVar2 = pnaVarArr[i5];
                        if (pnaVar2.F == uoaVar.s1) {
                            if (z && (m = pnaVar2.r.m(uoaVar.s)) != null) {
                                uoaVar.w = m.getTop();
                            }
                            pna pnaVar3 = pnaVarArr[i5];
                            pnaVar3.x.g1(uoaVar.s, (-pnaVar3.h.getPaddingTop()) + uoaVar.w);
                        }
                    }
                } else {
                    uoaVar.i1();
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
                i = ((e) ((cw1) this.e)).currentAccount;
                this.c = es7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public hr1(cw1 cw1Var, boolean z, Runnable runnable) {
        this.e = cw1Var;
        this.b = z;
        this.d = runnable;
    }
}
