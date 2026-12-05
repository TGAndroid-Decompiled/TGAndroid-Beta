package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class gr1 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final boolean b;
    public int c;
    public final Object d;
    public final nt7 e;

    public gr1(bqa bqaVar, boolean z, int i, xoa xoaVar) {
        this.e = bqaVar;
        this.b = z;
        this.c = i;
        this.d = xoaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        yd9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        nt7 nt7Var = this.e;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) nt7Var;
                bw1Var.g6 = true;
                ((e) bw1Var).fragmentBeginToShow = true;
                bw1Var.ua = null;
                if (z) {
                    bw1Var.Ja = false;
                }
                aVar = ((e) bw1Var).actionBar;
                aVar.invalidate();
                bw1Var.m1.invalidate();
                pl.f3(new bp1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                bqa bqaVar = (bqa) nt7Var;
                int[] iArr = bqaVar.p1;
                xoa[] xoaVarArr = bqaVar.n0;
                bqaVar.r1 = false;
                if (z) {
                    int i3 = bqaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        tla.A(i3);
                    } else if (bqaVar.Y(((xoa) obj).F) >= 5) {
                        tla.E(bqaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < xoaVarArr.length; i4++) {
                    xoa xoaVar = xoaVarArr[i4];
                    if (xoaVar != null && xoaVar.h != null && (((i = xoaVar.F) == 0 || bqa.m0(i)) && (adapter = xoaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            bqaVar.w1[0].g(false);
                        }
                        if (z) {
                            xoaVarArr[i4].x.x1(iArr[i2]);
                            xoaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                pl.X3(xoaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        xoaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (bqaVar.s >= 0) {
                    for (int i5 = 0; i5 < xoaVarArr.length; i5++) {
                        xoa xoaVar2 = xoaVarArr[i5];
                        if (xoaVar2.F == bqaVar.s1) {
                            if (z && (m = xoaVar2.r.m(bqaVar.s)) != null) {
                                bqaVar.w = m.getTop();
                            }
                            xoa xoaVar3 = xoaVarArr[i5];
                            xoaVar3.x.g1(bqaVar.s, (-xoaVar3.h.getPaddingTop()) + bqaVar.w);
                        }
                    }
                } else {
                    bqaVar.i1();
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
                this.c = rt7.f(i).p(null, this.c, true);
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
