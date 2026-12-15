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
    public final ov7 e;

    public nr1(rsa rsaVar, boolean z, int i, lra lraVar) {
        this.e = rsaVar;
        this.b = z;
        this.c = i;
        this.d = lraVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        jg9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        ov7 ov7Var = this.e;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) ov7Var;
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
                rsa rsaVar = (rsa) ov7Var;
                int[] iArr = rsaVar.p1;
                lra[] lraVarArr = rsaVar.n0;
                rsaVar.r1 = false;
                if (z) {
                    int i3 = rsaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        hoa.A(i3);
                    } else if (rsaVar.Y(((lra) obj).F) >= 5) {
                        hoa.E(rsaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < lraVarArr.length; i4++) {
                    lra lraVar = lraVarArr[i4];
                    if (lraVar != null && lraVar.h != null && (((i = lraVar.F) == 0 || rsa.m0(i)) && (adapter = lraVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            rsaVar.w1[0].g(false);
                        }
                        if (z) {
                            lraVarArr[i4].x.x1(iArr[i2]);
                            lraVarArr[i4].h.d0();
                            if (adapter.b() == b2) {
                                bm.Y3(lraVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        lraVarArr[i4].n.setVisibility(8);
                    }
                }
                if (rsaVar.s >= 0) {
                    for (int i5 = 0; i5 < lraVarArr.length; i5++) {
                        lra lraVar2 = lraVarArr[i5];
                        if (lraVar2.F == rsaVar.s1) {
                            if (z && (m = lraVar2.r.m(rsaVar.s)) != null) {
                                rsaVar.w = m.getTop();
                            }
                            lra lraVar3 = lraVarArr[i5];
                            lraVar3.x.g1(rsaVar.s, (-lraVar3.h.getPaddingTop()) + rsaVar.w);
                        }
                    }
                } else {
                    rsaVar.i1();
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
                this.c = sv7.f(i).p(null, this.c, true);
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
