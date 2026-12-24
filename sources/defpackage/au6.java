package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class au6 extends kua {
    public final bu6 k2;

    public au6(bu6 bu6Var, Context context, long j, cua cuaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, bu6 bu6Var2, zt6 zt6Var, k0c k0cVar, sm0 sm0Var) {
        super(context, j, cuaVar, 0, null, chatFull, userFull, i, 0, bu6Var2, zt6Var, 0, k0cVar, sm0Var);
        this.k2 = bu6Var;
    }

    @Override
    public final boolean I() {
        bu6 bu6Var = this.k2;
        if (!bu6Var.d0() && bu6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void P0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        bu6 bu6Var = this.k2;
        bu6Var.w = sparseArray;
        l61 l61Var = bu6Var.O;
        if (l61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            l61Var.setEnabled(z);
            bu6Var.O.c(size, true);
            if (bu6Var.S.getClosestTab() == 8) {
                bu6Var.O.i(wi6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void X0(boolean z) {
        bu6 bu6Var = this.k2;
        bm.C2(bu6Var.getParentActivity(), bu6.a0(bu6Var));
    }

    @Override
    public final void Y0() {
        super.Y0();
        this.k2.f0();
    }

    @Override
    public final void Z0(float f) {
        int i;
        bu6 bu6Var = this.k2;
        if (bu6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        tq6 tq6Var = bu6Var.K;
        if (tq6Var != null && bu6Var.M != i) {
            bu6Var.M = i;
            tq6Var.r(bu6Var.L[i], true);
        }
        bu6Var.g0(true);
    }

    @Override
    public final int getInitialTab() {
        return this.k2.T;
    }

    @Override
    public final String getStoriesHashtag() {
        return this.k2.h;
    }

    @Override
    public final String getStoriesHashtagUsername() {
        return this.k2.n;
    }

    @Override
    public final boolean k0() {
        bu6 bu6Var = this.k2;
        if (bu6Var.a == 0 && bu6Var.e == bu6Var.getUserConfig().e() && bu6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l0() {
        return this.k2.d0();
    }

    @Override
    public final boolean n0() {
        if (this.k2.a == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean q() {
        return !this.k2.d0();
    }

    @Override
    public final void r1(boolean z) {
        if (this.o1 != z) {
            super.r1(z);
            bu6 bu6Var = this.k2;
            if (bu6Var.d0()) {
                if (z) {
                    x1(null);
                }
                this.z1 = z;
            }
            mn0 mn0Var = bu6Var.P;
            if (mn0Var != null) {
                mn0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean y0() {
        return this.k2.d0();
    }
}
