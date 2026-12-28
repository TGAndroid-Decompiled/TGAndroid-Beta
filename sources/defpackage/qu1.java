package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qu1 extends dhe {
    public yv1 w0;

    @Override
    public final void H(int i, int i2, xa7 xa7Var) {
        a aVar;
        a aVar2;
        ra7 d7;
        yv1 yv1Var = this.w0;
        if (yv1Var != null) {
            int min = Math.min(i2, yv1Var.getMessagesController().r4.d2.f() + i);
            if (xa7Var.h1() != 0 && (d7 = this.w0.d7(xa7Var.h1())) != null && !d7.i) {
                xa7Var = d7.h;
            }
            if (xa7Var != null) {
                pv1 b = pv1.b(i, min, xa7Var);
                if (b.i != null) {
                    rs1 rs1Var = this.w0.e0;
                    boolean z = false;
                    if (rs1Var != null && rs1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.S5(false);
                            }
                        }
                        this.w0.tc(xa7Var, b);
                        rs1 rs1Var2 = this.w0.e0;
                        if (rs1Var2 != null) {
                            rs1Var2.u1();
                            return;
                        }
                        return;
                    }
                    yv1 yv1Var2 = this.w0;
                    yv1Var2.I5 = b;
                    yv1Var2.K5 = xa7Var;
                    if (yv1Var2.h != null) {
                        z = true;
                    }
                    yv1Var2.C5 = new bb7(z, yv1Var2.i8(), pe2.p0(this.w0.e));
                    yv1 yv1Var3 = this.w0;
                    yv1Var3.C5.f(yv1Var3.K5, yv1Var3.d7(xa7Var.h1()), this.w0.a(), this.w0.I5);
                    Bundle k = rh4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    zm3 zm3Var = new zm3(k);
                    yv1 yv1Var4 = this.w0;
                    zm3Var.H2 = yv1Var4;
                    yv1Var4.presentFragment(zm3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        yv1 yv1Var;
        yv1 yv1Var2 = this.w0;
        if ((yv1Var2 == null || yv1Var2.a() != 489000) && (yv1Var = this.w0) != null) {
            if (fj3.B(yv1Var.a()) || !this.w0.i8()) {
                jhe jheVar = this.W;
                if (jheVar != null && ((od2) jheVar).getMessageObject() != null && ((od2) this.W).getMessageObject().k != null && ((od2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(yv1 yv1Var) {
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
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.d():boolean");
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
    public final wie p() {
        yv1 yv1Var = this.w0;
        if (yv1Var != null) {
            return yv1Var.Na;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return aje.u0(i, this.w0.Na);
    }
}
