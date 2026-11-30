package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class rt1 extends rob {
    public cv1 w0;

    @Override
    public final void H(int i, int i2, y57 y57Var) {
        a aVar;
        a aVar2;
        t57 S6;
        cv1 cv1Var = this.w0;
        if (cv1Var != null) {
            int min = Math.min(i2, cv1Var.getMessagesController().l4.V1.f() + i);
            if (y57Var.c1() != 0 && (S6 = this.w0.S6(y57Var.c1())) != null && !S6.i) {
                y57Var = S6.h;
            }
            if (y57Var != null) {
                ru1 b = ru1.b(i, min, y57Var);
                if (b.i != null) {
                    pr1 pr1Var = this.w0.a0;
                    boolean z = false;
                    if (pr1Var != null && pr1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.z()) {
                                this.w0.K5(false);
                            }
                        }
                        this.w0.dc(y57Var, b);
                        pr1 pr1Var2 = this.w0.a0;
                        if (pr1Var2 != null) {
                            pr1Var2.o1();
                            return;
                        }
                        return;
                    }
                    cv1 cv1Var2 = this.w0;
                    cv1Var2.D5 = b;
                    cv1Var2.F5 = y57Var;
                    if (cv1Var2.h != null) {
                        z = true;
                    }
                    cv1Var2.x5 = new c67(z, cv1Var2.Z7(), fd2.p0(this.w0.e));
                    cv1 cv1Var3 = this.w0;
                    cv1Var3.x5.f(cv1Var3.F5, cv1Var3.S6(y57Var.c1()), this.w0.a(), this.w0.D5);
                    Bundle j = me4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    dk3 dk3Var = new dk3(j);
                    cv1 cv1Var4 = this.w0;
                    dk3Var.E2 = cv1Var4;
                    cv1Var4.presentFragment(dk3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        cv1 cv1Var;
        cv1 cv1Var2 = this.w0;
        if ((cv1Var2 == null || cv1Var2.a() != 489000) && (cv1Var = this.w0) != null) {
            if (fg3.B(cv1Var.a()) || !this.w0.Z7()) {
                xob xobVar = this.W;
                if (xobVar != null && ((ec2) xobVar).getMessageObject() != null && ((ec2) this.W).getMessageObject().k != null && ((ec2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(cv1 cv1Var) {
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
                this.w0 = cv1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rt1.d():boolean");
    }

    @Override
    public final int n() {
        cv1 cv1Var = this.w0;
        if (cv1Var == null) {
            return 0;
        }
        return cv1Var.Za;
    }

    @Override
    public final int o() {
        cv1 cv1Var = this.w0;
        if (cv1Var == null) {
            return 0;
        }
        return (int) cv1Var.Q9;
    }

    @Override
    public final kqb p() {
        cv1 cv1Var = this.w0;
        if (cv1Var != null) {
            return cv1Var.Ca;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return pqb.v0(i, this.w0.Ca);
    }
}
