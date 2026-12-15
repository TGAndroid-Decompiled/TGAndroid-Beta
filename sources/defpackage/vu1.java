package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class vu1 extends zvb {
    public gw1 w0;

    @Override
    public final void H(int i, int i2, xa7 xa7Var) {
        a aVar;
        a aVar2;
        sa7 S6;
        gw1 gw1Var = this.w0;
        if (gw1Var != null) {
            int min = Math.min(i2, gw1Var.getMessagesController().n4.W1.f() + i);
            if (xa7Var.d1() != 0 && (S6 = this.w0.S6(xa7Var.d1())) != null && !S6.i) {
                xa7Var = S6.h;
            }
            if (xa7Var != null) {
                vv1 b = vv1.b(i, min, xa7Var);
                if (b.i != null) {
                    ws1 ws1Var = this.w0.a0;
                    boolean z = false;
                    if (ws1Var != null && ws1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.K5(false);
                            }
                        }
                        this.w0.dc(xa7Var, b);
                        ws1 ws1Var2 = this.w0.a0;
                        if (ws1Var2 != null) {
                            ws1Var2.n1();
                            return;
                        }
                        return;
                    }
                    gw1 gw1Var2 = this.w0;
                    gw1Var2.D5 = b;
                    gw1Var2.F5 = xa7Var;
                    if (gw1Var2.h != null) {
                        z = true;
                    }
                    gw1Var2.x5 = new bb7(z, gw1Var2.W7(), bf2.p0(this.w0.e));
                    gw1 gw1Var3 = this.w0;
                    gw1Var3.x5.f(gw1Var3.F5, gw1Var3.S6(xa7Var.d1()), this.w0.a(), this.w0.D5);
                    Bundle j = go4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    nm3 nm3Var = new nm3(j);
                    gw1 gw1Var4 = this.w0;
                    nm3Var.E2 = gw1Var4;
                    gw1Var4.presentFragment(nm3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        gw1 gw1Var;
        gw1 gw1Var2 = this.w0;
        if ((gw1Var2 == null || gw1Var2.a() != 489000) && (gw1Var = this.w0) != null) {
            if (ri3.B(gw1Var.a()) || !this.w0.W7()) {
                fwb fwbVar = this.W;
                if (fwbVar != null && ((yd2) fwbVar).getMessageObject() != null && ((yd2) this.W).getMessageObject().k != null && ((yd2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(gw1 gw1Var) {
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
                this.w0 = gw1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu1.d():boolean");
    }

    @Override
    public final int n() {
        gw1 gw1Var = this.w0;
        if (gw1Var == null) {
            return 0;
        }
        return gw1Var.db;
    }

    @Override
    public final int o() {
        gw1 gw1Var = this.w0;
        if (gw1Var == null) {
            return 0;
        }
        return (int) gw1Var.R9;
    }

    @Override
    public final rxb p() {
        gw1 gw1Var = this.w0;
        if (gw1Var != null) {
            return gw1Var.Ga;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return vxb.u0(i, this.w0.Ga);
    }
}
