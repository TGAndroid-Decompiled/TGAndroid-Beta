package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class oq6 extends bqa {
    public final pq6 z2;

    public oq6(pq6 pq6Var, Context context, long j, tpa tpaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, pq6 pq6Var2, nq6 nq6Var, hvb hvbVar, jm0 jm0Var) {
        super(context, j, tpaVar, 0, null, chatFull, userFull, i, 0, pq6Var2, nq6Var, 0, hvbVar, jm0Var);
        this.z2 = pq6Var;
    }

    @Override
    public final boolean I() {
        pq6 pq6Var = this.z2;
        if (!pq6Var.d0() && pq6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        pq6 pq6Var = this.z2;
        pq6Var.w = sparseArray;
        b61 b61Var = pq6Var.O;
        if (b61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            b61Var.setEnabled(z);
            pq6Var.O.c(size, true);
            if (pq6Var.S.getClosestTab() == 8) {
                pq6Var.O.i(ag6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        pq6 pq6Var = this.z2;
        pl.A2(pq6Var.getParentActivity(), pq6.a0(pq6Var));
    }

    @Override
    public final void W0() {
        super.W0();
        this.z2.f0();
    }

    @Override
    public final void X0(float f) {
        int i;
        pq6 pq6Var = this.z2;
        if (pq6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        sn6 sn6Var = pq6Var.K;
        if (sn6Var != null && pq6Var.M != i) {
            pq6Var.M = i;
            sn6Var.r(pq6Var.L[i], true);
        }
        pq6Var.g0(true);
    }

    @Override
    public final int getInitialTab() {
        return this.z2.T;
    }

    @Override
    public final String getStoriesHashtag() {
        return this.z2.h;
    }

    @Override
    public final String getStoriesHashtagUsername() {
        return this.z2.n;
    }

    @Override
    public final boolean k0() {
        pq6 pq6Var = this.z2;
        if (pq6Var.a == 0 && pq6Var.e == pq6Var.getUserConfig().e() && pq6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l0() {
        return this.z2.d0();
    }

    @Override
    public final boolean n0() {
        if (this.z2.a == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            pq6 pq6Var = this.z2;
            if (pq6Var.d0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            dn0 dn0Var = pq6Var.P;
            if (dn0Var != null) {
                dn0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean s() {
        return !this.z2.d0();
    }

    @Override
    public final boolean w0() {
        return this.z2.d0();
    }
}
