package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ou1 extends dpb {
    public zv1 w0;

    @Override
    public final void H(int i, int i2, s67 s67Var) {
        a aVar;
        a aVar2;
        n67 T6;
        zv1 zv1Var = this.w0;
        if (zv1Var != null) {
            int min = Math.min(i2, zv1Var.getMessagesController().m4.V1.f() + i);
            if (s67Var.c1() != 0 && (T6 = this.w0.T6(s67Var.c1())) != null && !T6.i) {
                s67Var = T6.h;
            }
            if (s67Var != null) {
                ov1 b = ov1.b(i, min, s67Var);
                if (b.i != null) {
                    ns1 ns1Var = this.w0.a0;
                    boolean z = false;
                    if (ns1Var != null && ns1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.z()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.fc(s67Var, b);
                        ns1 ns1Var2 = this.w0.a0;
                        if (ns1Var2 != null) {
                            ns1Var2.q1();
                            return;
                        }
                        return;
                    }
                    zv1 zv1Var2 = this.w0;
                    zv1Var2.D5 = b;
                    zv1Var2.F5 = s67Var;
                    if (zv1Var2.h != null) {
                        z = true;
                    }
                    zv1Var2.x5 = new w67(z, zv1Var2.a8(), de2.p0(this.w0.e));
                    zv1 zv1Var3 = this.w0;
                    zv1Var3.x5.f(zv1Var3.F5, zv1Var3.T6(s67Var.c1()), this.w0.a(), this.w0.D5);
                    Bundle j = te4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    bl3 bl3Var = new bl3(j);
                    zv1 zv1Var4 = this.w0;
                    bl3Var.E2 = zv1Var4;
                    zv1Var4.presentFragment(bl3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        zv1 zv1Var;
        zv1 zv1Var2 = this.w0;
        if ((zv1Var2 == null || zv1Var2.a() != 489000) && (zv1Var = this.w0) != null) {
            if (fh3.B(zv1Var.a()) || !this.w0.a8()) {
                jpb jpbVar = this.W;
                if (jpbVar != null && ((bd2) jpbVar).getMessageObject() != null && ((bd2) this.W).getMessageObject().k != null && ((bd2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(zv1 zv1Var) {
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
                this.w0 = zv1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ou1.d():boolean");
    }

    @Override
    public final int n() {
        zv1 zv1Var = this.w0;
        if (zv1Var == null) {
            return 0;
        }
        return zv1Var.Za;
    }

    @Override
    public final int o() {
        zv1 zv1Var = this.w0;
        if (zv1Var == null) {
            return 0;
        }
        return (int) zv1Var.Q9;
    }

    @Override
    public final wqb p() {
        zv1 zv1Var = this.w0;
        if (zv1Var != null) {
            return zv1Var.Ca;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return brb.v0(i, this.w0.Ca);
    }
}
