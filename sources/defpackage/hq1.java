package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class hq1 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final boolean b;
    public int c;
    public final Object d;
    public final hq7 e;

    public hq1(yma ymaVar, boolean z, int i, tla tlaVar) {
        this.e = ymaVar;
        this.b = z;
        this.c = i;
        this.d = tlaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        xa9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        hq7 hq7Var = this.e;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) hq7Var;
                cv1Var.g6 = true;
                ((e) cv1Var).fragmentBeginToShow = true;
                cv1Var.ua = null;
                if (z) {
                    cv1Var.Ja = false;
                }
                aVar = ((e) cv1Var).actionBar;
                aVar.invalidate();
                cv1Var.m1.invalidate();
                hl.e3(new io1(this, (byte) 3), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                yma ymaVar = (yma) hq7Var;
                int[] iArr = ymaVar.p1;
                tla[] tlaVarArr = ymaVar.n0;
                ymaVar.r1 = false;
                if (z) {
                    int i3 = ymaVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        qia.A(i3);
                    } else if (ymaVar.W(((tla) obj).F) >= 5) {
                        qia.E(ymaVar.t1);
                    }
                }
                for (int i4 = 0; i4 < tlaVarArr.length; i4++) {
                    tla tlaVar = tlaVarArr[i4];
                    if (tlaVar != null && tlaVar.h != null && (((i = tlaVar.F) == 0 || yma.j0(i)) && (adapter = tlaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            ymaVar.w1[0].g(false);
                        }
                        if (z) {
                            tlaVarArr[i4].x.x1(iArr[i2]);
                            tlaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                hl.W3(tlaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        tlaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (ymaVar.s >= 0) {
                    for (int i5 = 0; i5 < tlaVarArr.length; i5++) {
                        tla tlaVar2 = tlaVarArr[i5];
                        if (tlaVar2.F == ymaVar.s1) {
                            if (z && (m = tlaVar2.r.m(ymaVar.s)) != null) {
                                ymaVar.w = m.getTop();
                            }
                            tla tlaVar3 = tlaVarArr[i5];
                            tlaVar3.x.g1(ymaVar.s, (-tlaVar3.h.getPaddingTop()) + ymaVar.w);
                        }
                    }
                } else {
                    ymaVar.e1();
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
                i = ((e) ((cv1) this.e)).currentAccount;
                this.c = lq7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public hq1(cv1 cv1Var, boolean z, Runnable runnable) {
        this.e = cv1Var;
        this.b = z;
        this.d = runnable;
    }
}
