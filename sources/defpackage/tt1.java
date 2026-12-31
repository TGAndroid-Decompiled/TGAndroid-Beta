package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class tt1 extends bte {
    public wu1 w0;

    @Override
    public final void H(int i, int i2, z77 z77Var) {
        a aVar;
        a aVar2;
        u77 d7;
        wu1 wu1Var = this.w0;
        if (wu1Var != null) {
            int min = Math.min(i2, wu1Var.getMessagesController().r4.f2.f() + i);
            if (z77Var.h1() != 0 && (d7 = this.w0.d7(z77Var.h1())) != null && !d7.i) {
                z77Var = d7.h;
            }
            if (z77Var != null) {
                nu1 b = nu1.b(i, min, z77Var);
                if (b.i != null) {
                    xr1 xr1Var = this.w0.e0;
                    boolean z = false;
                    if (xr1Var != null && xr1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.S5(false);
                            }
                        }
                        this.w0.vc(z77Var, b);
                        xr1 xr1Var2 = this.w0.e0;
                        if (xr1Var2 != null) {
                            xr1Var2.v1();
                            return;
                        }
                        return;
                    }
                    wu1 wu1Var2 = this.w0;
                    wu1Var2.I5 = b;
                    wu1Var2.K5 = z77Var;
                    if (wu1Var2.h != null) {
                        z = true;
                    }
                    wu1Var2.C5 = new d87(z, wu1Var2.i8(), gd2.p0(this.w0.e));
                    wu1 wu1Var3 = this.w0;
                    wu1Var3.C5.f(wu1Var3.K5, wu1Var3.d7(z77Var.h1()), this.w0.a(), this.w0.I5);
                    Bundle l = of4.l(3, "onlySelect", "dialogsType", true);
                    l.putBoolean("quote", true);
                    l.putInt("messagesCount", 1);
                    l.putBoolean("canSelectTopics", true);
                    jl3 jl3Var = new jl3(l);
                    wu1 wu1Var4 = this.w0;
                    jl3Var.H2 = wu1Var4;
                    wu1Var4.presentFragment(jl3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        wu1 wu1Var;
        wu1 wu1Var2 = this.w0;
        if ((wu1Var2 == null || wu1Var2.a() != 489000) && (wu1Var = this.w0) != null) {
            if (nth.B(wu1Var.a()) || !this.w0.i8()) {
                hte hteVar = this.W;
                if (hteVar != null && ((hc2) hteVar).getMessageObject() != null && ((hc2) this.W).getMessageObject().k != null && ((hc2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt1.d():boolean");
    }

    public final void d0(wu1 wu1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i < sparseArray.size()) {
                ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
                i++;
            } else {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = wu1Var;
                return;
            }
        }
    }

    @Override
    public final int n() {
        wu1 wu1Var = this.w0;
        if (wu1Var == null) {
            return 0;
        }
        return wu1Var.kb;
    }

    @Override
    public final int o() {
        wu1 wu1Var = this.w0;
        if (wu1Var == null) {
            return 0;
        }
        return (int) wu1Var.Y9;
    }

    @Override
    public final wue p() {
        wu1 wu1Var = this.w0;
        if (wu1Var != null) {
            return wu1Var.Na;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return ave.u0(i, this.w0.Na);
    }
}
