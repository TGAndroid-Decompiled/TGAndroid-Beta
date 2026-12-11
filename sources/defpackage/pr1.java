package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pr1 extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final boolean b;
    public int c;
    public final Object d;
    public final nu7 e;

    public pr1(era eraVar, boolean z, int i, ypa ypaVar) {
        this.e = eraVar;
        this.b = z;
        this.c = i;
        this.d = ypaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        View m;
        int i;
        df9 adapter;
        byte b = this.a;
        Object obj = this.d;
        boolean z = this.b;
        nu7 nu7Var = this.e;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) nu7Var;
                hw1Var.g6 = true;
                ((e) hw1Var).fragmentBeginToShow = true;
                hw1Var.ya = null;
                if (z) {
                    hw1Var.Na = false;
                }
                aVar = ((e) hw1Var).actionBar;
                aVar.invalidate();
                hw1Var.m1.invalidate();
                am.g3(new jp1(this, (byte) 5), 32L);
                ((Runnable) obj).run();
                return;
            default:
                int i2 = this.c;
                era eraVar = (era) nu7Var;
                int[] iArr = eraVar.p1;
                ypa[] ypaVarArr = eraVar.n0;
                eraVar.r1 = false;
                if (z) {
                    int i3 = eraVar.t1;
                    iArr[i2] = i3;
                    if (i2 == 0) {
                        uma.A(i3);
                    } else if (eraVar.Y(((ypa) obj).F) >= 5) {
                        uma.E(eraVar.t1);
                    }
                }
                for (int i4 = 0; i4 < ypaVarArr.length; i4++) {
                    ypa ypaVar = ypaVarArr[i4];
                    if (ypaVar != null && ypaVar.h != null && (((i = ypaVar.F) == 0 || era.m0(i)) && (adapter = ypaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            eraVar.w1[0].g(false);
                        }
                        if (z) {
                            ypaVarArr[i4].x.x1(iArr[i2]);
                            ypaVarArr[i4].h.c0();
                            if (adapter.b() == b2) {
                                am.Y3(ypaVarArr[i4].h);
                            } else {
                                adapter.f();
                            }
                        }
                        ypaVarArr[i4].n.setVisibility(8);
                    }
                }
                if (eraVar.s >= 0) {
                    for (int i5 = 0; i5 < ypaVarArr.length; i5++) {
                        ypa ypaVar2 = ypaVarArr[i5];
                        if (ypaVar2.F == eraVar.s1) {
                            if (z && (m = ypaVar2.r.m(eraVar.s)) != null) {
                                eraVar.w = m.getTop();
                            }
                            ypa ypaVar3 = ypaVarArr[i5];
                            ypaVar3.x.g1(eraVar.s, (-ypaVar3.h.getPaddingTop()) + eraVar.w);
                        }
                    }
                } else {
                    eraVar.i1();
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
                i = ((e) ((hw1) this.e)).currentAccount;
                this.c = ru7.f(i).p(null, this.c, true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public pr1(hw1 hw1Var, boolean z, Runnable runnable) {
        this.e = hw1Var;
        this.b = z;
        this.d = runnable;
    }
}
