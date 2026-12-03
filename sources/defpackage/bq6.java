package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class bq6 extends toa {
    public final cq6 x2;

    public bq6(cq6 cq6Var, Context context, long j, loa loaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, cq6 cq6Var2, aq6 aq6Var, rtb rtbVar, im0 im0Var) {
        super(context, j, loaVar, 0, null, chatFull, userFull, i, 0, cq6Var2, aq6Var, 0, rtbVar, im0Var);
        this.x2 = cq6Var;
    }

    @Override
    public final boolean H() {
        cq6 cq6Var = this.x2;
        if (!cq6Var.d0() && cq6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void J0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        cq6 cq6Var = this.x2;
        cq6Var.w = sparseArray;
        a61 a61Var = cq6Var.O;
        if (a61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            a61Var.setEnabled(z);
            cq6Var.O.c(size, true);
            if (cq6Var.S.getClosestTab() == 8) {
                cq6Var.O.i(of6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void R0(boolean z) {
        cq6 cq6Var = this.x2;
        ol.z2(cq6Var.getParentActivity(), cq6.a0(cq6Var));
    }

    @Override
    public final void S0() {
        super.S0();
        this.x2.f0();
    }

    @Override
    public final void T0(float f) {
        int i;
        cq6 cq6Var = this.x2;
        if (cq6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        gn6 gn6Var = cq6Var.K;
        if (gn6Var != null && cq6Var.M != i) {
            cq6Var.M = i;
            gn6Var.r(cq6Var.L[i], true);
        }
        cq6Var.g0(true);
    }

    @Override
    public final int getInitialTab() {
        return this.x2.T;
    }

    @Override
    public final String getStoriesHashtag() {
        return this.x2.h;
    }

    @Override
    public final String getStoriesHashtagUsername() {
        return this.x2.n;
    }

    @Override
    public final boolean h0() {
        cq6 cq6Var = this.x2;
        if (cq6Var.a == 0 && cq6Var.e == cq6Var.getUserConfig().e() && cq6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i0() {
        return this.x2.d0();
    }

    @Override
    public final boolean k0() {
        if (this.x2.a == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void l1(boolean z) {
        if (this.F1 != z) {
            super.l1(z);
            cq6 cq6Var = this.x2;
            if (cq6Var.d0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            cn0 cn0Var = cq6Var.P;
            if (cn0Var != null) {
                cn0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean q() {
        return !this.x2.d0();
    }

    @Override
    public final boolean s0() {
        return this.x2.d0();
    }
}
