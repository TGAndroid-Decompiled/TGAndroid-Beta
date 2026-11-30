package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class ko6 extends yma {
    public final lo6 x2;

    public ko6(lo6 lo6Var, Context context, long j, qma qmaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, lo6 lo6Var2, jo6 jo6Var, trb trbVar, ll0 ll0Var) {
        super(context, j, qmaVar, 0, null, chatFull, userFull, i, 0, lo6Var2, jo6Var, 0, trbVar, ll0Var);
        this.x2 = lo6Var;
    }

    @Override
    public final boolean H() {
        lo6 lo6Var = this.x2;
        if (!lo6Var.c0() && lo6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void J0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        lo6 lo6Var = this.x2;
        lo6Var.w = sparseArray;
        d51 d51Var = lo6Var.O;
        if (d51Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            d51Var.setEnabled(z);
            lo6Var.O.c(size, true);
            if (lo6Var.S.getClosestTab() == 8) {
                lo6Var.O.i(xd6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void R0(boolean z) {
        lo6 lo6Var = this.x2;
        hl.z2(lo6Var.getParentActivity(), lo6.Z(lo6Var));
    }

    @Override
    public final void S0() {
        super.S0();
        this.x2.e0();
    }

    @Override
    public final void T0(float f) {
        int i;
        lo6 lo6Var = this.x2;
        if (lo6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        ql6 ql6Var = lo6Var.K;
        if (ql6Var != null && lo6Var.M != i) {
            lo6Var.M = i;
            ql6Var.r(lo6Var.L[i], true);
        }
        lo6Var.f0(true);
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
        lo6 lo6Var = this.x2;
        if (lo6Var.a == 0 && lo6Var.e == lo6Var.getUserConfig().e() && lo6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i0() {
        return this.x2.c0();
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
            lo6 lo6Var = this.x2;
            if (lo6Var.c0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            fm0 fm0Var = lo6Var.P;
            if (fm0Var != null) {
                fm0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean q() {
        return !this.x2.c0();
    }

    @Override
    public final boolean s0() {
        return this.x2.c0();
    }
}
