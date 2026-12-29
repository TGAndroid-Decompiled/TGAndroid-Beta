package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ru1 extends zje {
    public yv1 w0;

    @Override
    public final void H(int i, int i2, dc7 dc7Var) {
        a aVar;
        a aVar2;
        xb7 d7;
        yv1 yv1Var = this.w0;
        if (yv1Var != null) {
            int min = Math.min(i2, yv1Var.getMessagesController().r4.f2.f() + i);
            if (dc7Var.h1() != 0 && (d7 = this.w0.d7(dc7Var.h1())) != null && !d7.i) {
                dc7Var = d7.h;
            }
            if (dc7Var != null) {
                pv1 b = pv1.b(i, min, dc7Var);
                if (b.i != null) {
                    ts1 ts1Var = this.w0.e0;
                    boolean z = false;
                    if (ts1Var != null && ts1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.S5(false);
                            }
                        }
                        this.w0.vc(dc7Var, b);
                        ts1 ts1Var2 = this.w0.e0;
                        if (ts1Var2 != null) {
                            ts1Var2.u1();
                            return;
                        }
                        return;
                    }
                    yv1 yv1Var2 = this.w0;
                    yv1Var2.I5 = b;
                    yv1Var2.K5 = dc7Var;
                    if (yv1Var2.h != null) {
                        z = true;
                    }
                    yv1Var2.C5 = new hc7(z, yv1Var2.i8(), qe2.p0(this.w0.e));
                    yv1 yv1Var3 = this.w0;
                    yv1Var3.C5.f(yv1Var3.K5, yv1Var3.d7(dc7Var.h1()), this.w0.a(), this.w0.I5);
                    Bundle k = sh4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    an3 an3Var = new an3(k);
                    yv1 yv1Var4 = this.w0;
                    an3Var.H2 = yv1Var4;
                    yv1Var4.presentFragment(an3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        yv1 yv1Var;
        yv1 yv1Var2 = this.w0;
        if ((yv1Var2 == null || yv1Var2.a() != 489000) && (yv1Var = this.w0) != null) {
            if (gj3.B(yv1Var.a()) || !this.w0.i8()) {
                fke fkeVar = this.W;
                if (fkeVar != null && ((pd2) fkeVar).getMessageObject() != null && ((pd2) this.W).getMessageObject().k != null && ((pd2) this.W).getMessageObject().k.noforwards) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru1.d():boolean");
    }

    public final void d0(yv1 yv1Var) {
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
                this.w0 = yv1Var;
                return;
            }
        }
    }

    @Override
    public final int n() {
        yv1 yv1Var = this.w0;
        if (yv1Var == null) {
            return 0;
        }
        return yv1Var.kb;
    }

    @Override
    public final int o() {
        yv1 yv1Var = this.w0;
        if (yv1Var == null) {
            return 0;
        }
        return (int) yv1Var.Y9;
    }

    @Override
    public final ule p() {
        yv1 yv1Var = this.w0;
        if (yv1Var != null) {
            return yv1Var.Na;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return yle.u0(i, this.w0.Na);
    }
}
