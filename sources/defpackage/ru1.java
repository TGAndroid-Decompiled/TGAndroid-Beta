package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ru1 extends asb {
    public cw1 w0;

    @Override
    public final void H(int i, int i2, u87 u87Var) {
        a aVar;
        a aVar2;
        p87 T6;
        cw1 cw1Var = this.w0;
        if (cw1Var != null) {
            int min = Math.min(i2, cw1Var.getMessagesController().n4.X1.f() + i);
            if (u87Var.d1() != 0 && (T6 = this.w0.T6(u87Var.d1())) != null && !T6.i) {
                u87Var = T6.h;
            }
            if (u87Var != null) {
                rv1 b = rv1.b(i, min, u87Var);
                if (b.i != null) {
                    os1 os1Var = this.w0.a0;
                    boolean z = false;
                    if (os1Var != null && os1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.B()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.dc(u87Var, b);
                        os1 os1Var2 = this.w0.a0;
                        if (os1Var2 != null) {
                            os1Var2.n1();
                            return;
                        }
                        return;
                    }
                    cw1 cw1Var2 = this.w0;
                    cw1Var2.D5 = b;
                    cw1Var2.F5 = u87Var;
                    if (cw1Var2.h != null) {
                        z = true;
                    }
                    cw1Var2.x5 = new y87(z, cw1Var2.Z7(), oe2.p0(this.w0.e));
                    cw1 cw1Var3 = this.w0;
                    cw1Var3.x5.f(cw1Var3.F5, cw1Var3.T6(u87Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = en4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    sl3 sl3Var = new sl3(j);
                    cw1 cw1Var4 = this.w0;
                    sl3Var.E2 = cw1Var4;
                    cw1Var4.presentFragment(sl3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        cw1 cw1Var;
        cw1 cw1Var2 = this.w0;
        if ((cw1Var2 == null || cw1Var2.a() != 489000) && (cw1Var = this.w0) != null) {
            if (vh3.B(cw1Var.a()) || !this.w0.Z7()) {
                gsb gsbVar = this.W;
                if (gsbVar != null && ((md2) gsbVar).getMessageObject() != null && ((md2) this.W).getMessageObject().k != null && ((md2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(cw1 cw1Var) {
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
                this.w0 = cw1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru1.d():boolean");
    }

    @Override
    public final int n() {
        cw1 cw1Var = this.w0;
        if (cw1Var == null) {
            return 0;
        }
        return cw1Var.ab;
    }

    @Override
    public final int o() {
        cw1 cw1Var = this.w0;
        if (cw1Var == null) {
            return 0;
        }
        return (int) cw1Var.R9;
    }

    @Override
    public final stb p() {
        cw1 cw1Var = this.w0;
        if (cw1Var != null) {
            return cw1Var.Da;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return wtb.v0(i, this.w0.Da);
    }
}
