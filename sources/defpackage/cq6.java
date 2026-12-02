package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class cq6 extends uoa {
    public final dq6 x2;

    public cq6(dq6 dq6Var, Context context, long j, moa moaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, dq6 dq6Var2, bq6 bq6Var, stb stbVar, im0 im0Var) {
        super(context, j, moaVar, 0, null, chatFull, userFull, i, 0, dq6Var2, bq6Var, 0, stbVar, im0Var);
        this.x2 = dq6Var;
    }

    @Override
    public final boolean H() {
        dq6 dq6Var = this.x2;
        if (!dq6Var.d0() && dq6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void J0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        dq6 dq6Var = this.x2;
        dq6Var.w = sparseArray;
        a61 a61Var = dq6Var.O;
        if (a61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            a61Var.setEnabled(z);
            dq6Var.O.c(size, true);
            if (dq6Var.S.getClosestTab() == 8) {
                dq6Var.O.i(pf6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void R0(boolean z) {
        dq6 dq6Var = this.x2;
        ol.z2(dq6Var.getParentActivity(), dq6.a0(dq6Var));
    }

    @Override
    public final void S0() {
        super.S0();
        this.x2.f0();
    }

    @Override
    public final void T0(float f) {
        int i;
        dq6 dq6Var = this.x2;
        if (dq6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        hn6 hn6Var = dq6Var.K;
        if (hn6Var != null && dq6Var.M != i) {
            dq6Var.M = i;
            hn6Var.r(dq6Var.L[i], true);
        }
        dq6Var.g0(true);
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
        dq6 dq6Var = this.x2;
        if (dq6Var.a == 0 && dq6Var.e == dq6Var.getUserConfig().e() && dq6Var.f == 0) {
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
            dq6 dq6Var = this.x2;
            if (dq6Var.d0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            cn0 cn0Var = dq6Var.P;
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
