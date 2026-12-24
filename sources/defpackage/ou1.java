package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ou1 extends ryb {
    public zv1 w0;

    @Override
    public final void H(int i, int i2, fc7 fc7Var) {
        a aVar;
        a aVar2;
        ac7 S6;
        zv1 zv1Var = this.w0;
        if (zv1Var != null) {
            int min = Math.min(i2, zv1Var.getMessagesController().n4.c2.f() + i);
            if (fc7Var.g1() != 0 && (S6 = this.w0.S6(fc7Var.g1())) != null && !S6.i) {
                fc7Var = S6.h;
            }
            if (fc7Var != null) {
                ov1 b = ov1.b(i, min, fc7Var);
                if (b.i != null) {
                    ps1 ps1Var = this.w0.b0;
                    boolean z = false;
                    if (ps1Var != null && ps1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.C()) {
                                this.w0.K5(false);
                            }
                        }
                        this.w0.gc(fc7Var, b);
                        ps1 ps1Var2 = this.w0.b0;
                        if (ps1Var2 != null) {
                            ps1Var2.o1();
                            return;
                        }
                        return;
                    }
                    zv1 zv1Var2 = this.w0;
                    zv1Var2.E5 = b;
                    zv1Var2.G5 = fc7Var;
                    if (zv1Var2.h != null) {
                        z = true;
                    }
                    zv1Var2.y5 = new jc7(z, zv1Var2.X7(), bf2.p0(this.w0.e));
                    zv1 zv1Var3 = this.w0;
                    zv1Var3.y5.f(zv1Var3.G5, zv1Var3.S6(fc7Var.g1()), this.w0.a(), this.w0.E5);
                    Bundle j = ho4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    om3 om3Var = new om3(j);
                    zv1 zv1Var4 = this.w0;
                    om3Var.E2 = zv1Var4;
                    zv1Var4.presentFragment(om3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        zv1 zv1Var;
        zv1 zv1Var2 = this.w0;
        if ((zv1Var2 == null || zv1Var2.a() != 489000) && (zv1Var = this.w0) != null) {
            if (qi3.B(zv1Var.a()) || !this.w0.X7()) {
                xyb xybVar = this.W;
                if (xybVar != null && ((yd2) xybVar).getMessageObject() != null && ((yd2) this.W).getMessageObject().k != null && ((yd2) this.W).getMessageObject().k.noforwards) {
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
        return zv1Var.fb;
    }

    @Override
    public final int o() {
        zv1 zv1Var = this.w0;
        if (zv1Var == null) {
            return 0;
        }
        return (int) zv1Var.T9;
    }

    @Override
    public final k0c p() {
        zv1 zv1Var = this.w0;
        if (zv1Var != null) {
            return zv1Var.Ia;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return p0c.u0(i, this.w0.Ia);
    }
}
