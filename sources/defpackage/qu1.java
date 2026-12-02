package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qu1 extends asb {
    public bw1 w0;

    @Override
    public final void H(int i, int i2, t87 t87Var) {
        a aVar;
        a aVar2;
        o87 T6;
        bw1 bw1Var = this.w0;
        if (bw1Var != null) {
            int min = Math.min(i2, bw1Var.getMessagesController().l4.W1.f() + i);
            if (t87Var.c1() != 0 && (T6 = this.w0.T6(t87Var.c1())) != null && !T6.i) {
                t87Var = T6.h;
            }
            if (t87Var != null) {
                qv1 b = qv1.b(i, min, t87Var);
                if (b.i != null) {
                    ns1 ns1Var = this.w0.a0;
                    boolean z = false;
                    if (ns1Var != null && ns1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.B()) {
                                this.w0.L5(false);
                            }
                        }
                        this.w0.ec(t87Var, b);
                        ns1 ns1Var2 = this.w0.a0;
                        if (ns1Var2 != null) {
                            ns1Var2.o1();
                            return;
                        }
                        return;
                    }
                    bw1 bw1Var2 = this.w0;
                    bw1Var2.D5 = b;
                    bw1Var2.F5 = t87Var;
                    if (bw1Var2.h != null) {
                        z = true;
                    }
                    bw1Var2.x5 = new x87(z, bw1Var2.Z7(), ne2.p0(this.w0.e));
                    bw1 bw1Var3 = this.w0;
                    bw1Var3.x5.f(bw1Var3.F5, bw1Var3.T6(t87Var.c1()), this.w0.a(), this.w0.D5);
                    Bundle j = jg4.j(3, "onlySelect", "dialogsType", true);
                    j.putBoolean("quote", true);
                    j.putInt("messagesCount", 1);
                    j.putBoolean("canSelectTopics", true);
                    rl3 rl3Var = new rl3(j);
                    bw1 bw1Var4 = this.w0;
                    rl3Var.E2 = bw1Var4;
                    bw1Var4.presentFragment(rl3Var);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        bw1 bw1Var;
        bw1 bw1Var2 = this.w0;
        if ((bw1Var2 == null || bw1Var2.a() != 489000) && (bw1Var = this.w0) != null) {
            if (uh3.B(bw1Var.a()) || !this.w0.Z7()) {
                gsb gsbVar = this.W;
                if (gsbVar != null && ((ld2) gsbVar).getMessageObject() != null && ((ld2) this.W).getMessageObject().k != null && ((ld2) this.W).getMessageObject().k.noforwards) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void c0(bw1 bw1Var) {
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
                this.w0 = bw1Var;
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
        bw1 bw1Var = this.w0;
        if (bw1Var == null) {
            return 0;
        }
        return bw1Var.ab;
    }

    @Override
    public final int o() {
        bw1 bw1Var = this.w0;
        if (bw1Var == null) {
            return 0;
        }
        return (int) bw1Var.R9;
    }

    @Override
    public final stb p() {
        bw1 bw1Var = this.w0;
        if (bw1Var != null) {
            return bw1Var.Da;
        }
        return null;
    }

    @Override
    public final int s(int i) {
        return xtb.v0(i, this.w0.Da);
    }
}
