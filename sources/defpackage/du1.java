package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class du1 extends hrb {
    public ov1 w0;

    @Override
    public final void H(int i, int i2, z77 z77Var) {
        a aVar;
        a aVar2;
        u77 T6;
        ov1 ov1Var = this.w0;
        if (ov1Var != null) {
            int min = Math.min(i2, ov1Var.getMessagesController().l4.W1.f() + i);
            if (z77Var.c1() != 0 && (T6 = this.w0.T6(z77Var.c1())) != null && !T6.i) {
                z77Var = T6.h;
            }
            if (z77Var != null) {
                dv1 b = dv1.b(i, min, z77Var);
                if (b.i != null) {
                    as1 as1Var = this.w0.a0;
                    boolean z = false;
                    if (as1Var != null && as1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.dc(z77Var, b);
                        as1 as1Var2 = this.w0.a0;
                        if (as1Var2 != null) {
                            as1Var2.o1();
                            return;
                        }
                        return;
                    }
                    ov1 ov1Var2 = this.w0;
                    ov1Var2.D5 = b;
                    ov1Var2.F5 = z77Var;
                    if (ov1Var2.h != null) {
                        z = true;
                    }
                    ov1Var2.x5 = new d87(z, ov1Var2.Z7(), ae2.p0(this.w0.e));
                    ov1 ov1Var3 = this.w0;
                    ov1Var3.x5.f(ov1Var3.F5, ov1Var3.T6(z77Var.c1()), this.w0.a(), this.w0.D5);
                    Bundle j = nf4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    yk3 yk3Var = new yk3(j);
                    ov1 ov1Var4 = this.w0;
                    yk3Var.E2 = ov1Var4;
                    ov1Var4.presentFragment(yk3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        ov1 ov1Var;
        ov1 ov1Var2 = this.w0;
        if ((ov1Var2 == null || ov1Var2.a() != 489000) && (ov1Var = this.w0) != null) {
            if (bh3.B(ov1Var.a()) || !this.w0.Z7()) {
                nrb nrbVar = this.W;
                if (nrbVar != null && ((yc2) nrbVar).getMessageObject() != null && ((yc2) this.W).getMessageObject().k != null && ((yc2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(ov1 ov1Var) {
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
                this.w0 = ov1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.du1.d():boolean");
    }

    @Override
    public final int n() {
        ov1 ov1Var = this.w0;
        if (ov1Var == null) {
            return 0;
        }
        return ov1Var.ab;
    }

    @Override
    public final int o() {
        ov1 ov1Var = this.w0;
        if (ov1Var == null) {
            return 0;
        }
        return (int) ov1Var.R9;
    }

    @Override
    public final atb p() {
        ov1 ov1Var = this.w0;
        if (ov1Var != null) {
            return ov1Var.Da;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return etb.v0(i, this.w0.Da);
    }
}
