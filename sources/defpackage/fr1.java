package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fr1 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final boolean b;
    public int c;
    public final Object d;
    public final kp7 e;

    public fr1(zla zlaVar, boolean z, int i, uka ukaVar) {
        this.e = zlaVar;
        this.b = z;
        this.c = i;
        this.d = ukaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        aa9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        kp7 kp7Var = this.e;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) kp7Var;
                zv1Var.g6 = true;
                ((e) zv1Var).fragmentBeginToShow = true;
                zv1Var.ta = null;
                if (z) {
                    zv1Var.Ia = false;
                }
                aVar = ((e) zv1Var).actionBar;
                aVar.invalidate();
                zv1Var.m1.invalidate();
                hm.d3(new zo1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                zla zlaVar = (zla) kp7Var;
                int[] iArr = zlaVar.p1;
                uka[] ukaVarArr = zlaVar.n0;
                zlaVar.r1 = false;
                if (z) {
                    int i3 = zlaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        rha.A(i3);
                    } else if (zlaVar.W(((uka) obj).F) >= 5) {
                        rha.E(zlaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < ukaVarArr.length; i4++) {
                    uka ukaVar = ukaVarArr[i4];
                    if (ukaVar != null && ukaVar.h != null && (((i = ukaVar.F) == 0 || zla.j0(i)) && (adapter = ukaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            zlaVar.w1[0].g(false);
                        }
                        if (z) {
                            ukaVarArr[i4].x.x1(iArr[i2]);
                            ukaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                hm.V3(ukaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        ukaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (zlaVar.s >= 0) {
                    for (int i5 = 0; i5 < ukaVarArr.length; i5++) {
                        uka ukaVar2 = ukaVarArr[i5];
                        if (ukaVar2.F == zlaVar.s1) {
                            if (z && (m = ukaVar2.r.m(zlaVar.s)) != null) {
                                zlaVar.w = m.getTop();
                            }
                            uka ukaVar3 = ukaVarArr[i5];
                            ukaVar3.x.g1(zlaVar.s, (-ukaVar3.h.getPaddingTop()) + zlaVar.w);
                        }
                    }
                } else {
                    zlaVar.e1();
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
                i = ((e) ((zv1) this.e)).currentAccount;
                this.c = op7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public fr1(zv1 zv1Var, boolean z, Runnable runnable) {
        this.e = zv1Var;
        this.b = z;
        this.d = runnable;
    }
}
