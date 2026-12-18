package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ov1 extends l4c {
    public zw1 w0;

    @Override
    public final void H(int i, int i2, ug7 ug7Var) {
        a aVar;
        a aVar2;
        pg7 Z6;
        zw1 zw1Var = this.w0;
        if (zw1Var != null) {
            int min = Math.min(i2, zw1Var.getMessagesController().q4.X1.f() + i);
            if (ug7Var.d1() != 0 && (Z6 = this.w0.Z6(ug7Var.d1())) != null && !Z6.i) {
                ug7Var = Z6.h;
            }
            if (ug7Var != null) {
                ow1 b = ow1.b(i, min, ug7Var);
                if (b.i != null) {
                    ot1 ot1Var = this.w0.d0;
                    boolean z = false;
                    if (ot1Var != null && ot1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.B()) {
                                this.w0.R5(false);
                            }
                        }
                        this.w0.kc(ug7Var, b);
                        ot1 ot1Var2 = this.w0.d0;
                        if (ot1Var2 != null) {
                            ot1Var2.q1();
                            return;
                        }
                        return;
                    }
                    zw1 zw1Var2 = this.w0;
                    zw1Var2.G5 = b;
                    zw1Var2.I5 = ug7Var;
                    if (zw1Var2.h != null) {
                        z = true;
                    }
                    zw1Var2.A5 = new yg7(z, zw1Var2.d8(), dg2.p0(this.w0.e));
                    zw1 zw1Var3 = this.w0;
                    zw1Var3.A5.f(zw1Var3.I5, zw1Var3.Z6(ug7Var.d1()), this.w0.a(), this.w0.G5);
                    Bundle k = nk4.k(3, "onlySelect", "dialogsType", true);
                    k.putBoolean("quote", true);
                    k.putInt("messagesCount", 1);
                    k.putBoolean("canSelectTopics", true);
                    bp3 bp3Var = new bp3(k);
                    zw1 zw1Var4 = this.w0;
                    bp3Var.H2 = zw1Var4;
                    zw1Var4.presentFragment(bp3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        zw1 zw1Var;
        zw1 zw1Var2 = this.w0;
        if ((zw1Var2 == null || zw1Var2.a() != 489000) && (zw1Var = this.w0) != null) {
            if (gl3.B(zw1Var.a()) || !this.w0.d8()) {
                r4c r4cVar = this.W;
                if (r4cVar != null && ((bf2) r4cVar).getMessageObject() != null && ((bf2) this.W).getMessageObject().k != null && ((bf2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(zw1 zw1Var) {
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
                this.w0 = zw1Var;
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov1.d():boolean");
    }

    @Override
    public final int n() {
        zw1 zw1Var = this.w0;
        if (zw1Var == null) {
            return 0;
        }
        return zw1Var.hb;
    }

    @Override
    public final int o() {
        zw1 zw1Var = this.w0;
        if (zw1Var == null) {
            return 0;
        }
        return (int) zw1Var.V9;
    }

    @Override
    public final f6c p() {
        zw1 zw1Var = this.w0;
        if (zw1Var != null) {
            return zw1Var.Ka;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return j6c.u0(i, this.w0.Ka);
    }
}
