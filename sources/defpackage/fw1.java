package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fw1 extends rpd {
    public rx1 w0;

    @Override
    public final void H(int i, int i2, vh7 vh7Var) {
        a aVar;
        a aVar2;
        qh7 d7;
        rx1 rx1Var = this.w0;
        if (rx1Var != null) {
            int min = Math.min(i2, rx1Var.getMessagesController().r4.e2.f() + i);
            if (vh7Var.g1() != 0 && (d7 = this.w0.d7(vh7Var.g1())) != null && !d7.i) {
                vh7Var = d7.h;
            }
            if (vh7Var != null) {
                gx1 b = gx1.b(i, min, vh7Var);
                if (b.i != null) {
                    eu1 eu1Var = this.w0.e0;
                    boolean z = false;
                    if (eu1Var != null && eu1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.S5(false);
                            }
                        }
                        this.w0.tc(vh7Var, b);
                        eu1 eu1Var2 = this.w0.e0;
                        if (eu1Var2 != null) {
                            eu1Var2.u1();
                            return;
                        }
                        return;
                    }
                    rx1 rx1Var2 = this.w0;
                    rx1Var2.I5 = b;
                    rx1Var2.K5 = vh7Var;
                    if (rx1Var2.h != null) {
                        z = true;
                    }
                    rx1Var2.C5 = new zh7(z, rx1Var2.i8(), yg2.p0(this.w0.e));
                    rx1 rx1Var3 = this.w0;
                    rx1Var3.C5.f(rx1Var3.K5, rx1Var3.d7(vh7Var.g1()), this.w0.a(), this.w0.I5);
                    Bundle k = kl4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    zp3 zp3Var = new zp3(k);
                    rx1 rx1Var4 = this.w0;
                    zp3Var.H2 = rx1Var4;
                    rx1Var4.presentFragment(zp3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        rx1 rx1Var;
        rx1 rx1Var2 = this.w0;
        if ((rx1Var2 == null || rx1Var2.a() != 489000) && (rx1Var = this.w0) != null) {
            if (dm3.B(rx1Var.a()) || !this.w0.i8()) {
                xpd xpdVar = this.W;
                if (xpdVar != null && ((wf2) xpdVar).getMessageObject() != null && ((wf2) this.W).getMessageObject().k != null && ((wf2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(rx1 rx1Var) {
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
                this.w0 = rx1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw1.d():boolean");
    }

    @Override
    public final int n() {
        rx1 rx1Var = this.w0;
        if (rx1Var == null) {
            return 0;
        }
        return rx1Var.kb;
    }

    @Override
    public final int o() {
        rx1 rx1Var = this.w0;
        if (rx1Var == null) {
            return 0;
        }
        return (int) rx1Var.Y9;
    }

    @Override
    public final krd p() {
        rx1 rx1Var = this.w0;
        if (rx1Var != null) {
            return rx1Var.Na;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return ord.u0(i, this.w0.Na);
    }
}
