package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class kw1 extends g5c {
    public wx1 w0;

    @Override
    public final void H(int i, int i2, qh7 qh7Var) {
        a aVar;
        a aVar2;
        lh7 a7;
        wx1 wx1Var = this.w0;
        if (wx1Var != null) {
            int min = Math.min(i2, wx1Var.getMessagesController().r4.c2.f() + i);
            if (qh7Var.g1() != 0 && (a7 = this.w0.a7(qh7Var.g1())) != null && !a7.i) {
                qh7Var = a7.h;
            }
            if (qh7Var != null) {
                lx1 b = lx1.b(i, min, qh7Var);
                if (b.i != null) {
                    ju1 ju1Var = this.w0.e0;
                    boolean z = false;
                    if (ju1Var != null && ju1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.E()) {
                                this.w0.R5(false);
                            }
                        }
                        this.w0.qc(qh7Var, b);
                        ju1 ju1Var2 = this.w0.e0;
                        if (ju1Var2 != null) {
                            ju1Var2.u1();
                            return;
                        }
                        return;
                    }
                    wx1 wx1Var2 = this.w0;
                    wx1Var2.H5 = b;
                    wx1Var2.J5 = qh7Var;
                    if (wx1Var2.h != null) {
                        z = true;
                    }
                    wx1Var2.B5 = new uh7(z, wx1Var2.f8(), fh2.p0(this.w0.e));
                    wx1 wx1Var3 = this.w0;
                    wx1Var3.B5.f(wx1Var3.J5, wx1Var3.a7(qh7Var.g1()), this.w0.a(), this.w0.H5);
                    Bundle k = pl4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    eq3 eq3Var = new eq3(k);
                    wx1 wx1Var4 = this.w0;
                    eq3Var.H2 = wx1Var4;
                    wx1Var4.presentFragment(eq3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        wx1 wx1Var;
        wx1 wx1Var2 = this.w0;
        if ((wx1Var2 == null || wx1Var2.a() != 489000) && (wx1Var = this.w0) != null) {
            if (im3.B(wx1Var.a()) || !this.w0.f8()) {
                m5c m5cVar = this.W;
                if (m5cVar != null && ((dg2) m5cVar).getMessageObject() != null && ((dg2) this.W).getMessageObject().k != null && ((dg2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(wx1 wx1Var) {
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
                this.w0 = wx1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.d():boolean");
    }

    @Override
    public final int n() {
        wx1 wx1Var = this.w0;
        if (wx1Var == null) {
            return 0;
        }
        return wx1Var.jb;
    }

    @Override
    public final int o() {
        wx1 wx1Var = this.w0;
        if (wx1Var == null) {
            return 0;
        }
        return (int) wx1Var.X9;
    }

    @Override
    public final z6c p() {
        wx1 wx1Var = this.w0;
        if (wx1Var != null) {
            return wx1Var.Ma;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return d7c.u0(i, this.w0.Ma);
    }
}
