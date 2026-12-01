package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class tq1 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final boolean b;
    public int c;
    public final Object d;
    public final jr7 e;

    public tq1(eoa eoaVar, boolean z, int i, zma zmaVar) {
        this.e = eoaVar;
        this.b = z;
        this.c = i;
        this.d = zmaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        bc9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        jr7 jr7Var = this.e;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) jr7Var;
                ov1Var.g6 = true;
                ((e) ov1Var).fragmentBeginToShow = true;
                ov1Var.ua = null;
                if (z) {
                    ov1Var.Ja = false;
                }
                aVar = ((e) ov1Var).actionBar;
                aVar.invalidate();
                ov1Var.m1.invalidate();
                gl.e3(new no1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                eoa eoaVar = (eoa) jr7Var;
                int[] iArr = eoaVar.p1;
                zma[] zmaVarArr = eoaVar.n0;
                eoaVar.r1 = false;
                if (z) {
                    int i3 = eoaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        vja.A(i3);
                    } else if (eoaVar.W(((zma) obj).F) >= 5) {
                        vja.E(eoaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < zmaVarArr.length; i4++) {
                    zma zmaVar = zmaVarArr[i4];
                    if (zmaVar != null && zmaVar.h != null && (((i = zmaVar.F) == 0 || eoa.j0(i)) && (adapter = zmaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            eoaVar.w1[0].g(false);
                        }
                        if (z) {
                            zmaVarArr[i4].x.x1(iArr[i2]);
                            zmaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                gl.W3(zmaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        zmaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (eoaVar.s >= 0) {
                    for (int i5 = 0; i5 < zmaVarArr.length; i5++) {
                        zma zmaVar2 = zmaVarArr[i5];
                        if (zmaVar2.F == eoaVar.s1) {
                            if (z && (m = zmaVar2.r.m(eoaVar.s)) != null) {
                                eoaVar.w = m.getTop();
                            }
                            zma zmaVar3 = zmaVarArr[i5];
                            zmaVar3.x.g1(eoaVar.s, (-zmaVar3.h.getPaddingTop()) + eoaVar.w);
                        }
                    }
                } else {
                    eoaVar.e1();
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
                i = ((e) ((ov1) this.e)).currentAccount;
                this.c = nr7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public tq1(ov1 ov1Var, boolean z, Runnable runnable) {
        this.e = ov1Var;
        this.b = z;
        this.d = runnable;
    }
}
