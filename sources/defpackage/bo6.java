package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class bo6 extends zla {
    public final co6 x2;

    public bo6(co6 co6Var, Context context, long j, rla rlaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, co6 co6Var2, ao6 ao6Var, wqb wqbVar, lm0 lm0Var) {
        super(context, j, rlaVar, 0, null, chatFull, userFull, i, 0, co6Var2, ao6Var, 0, wqbVar, lm0Var);
        this.x2 = co6Var;
    }

    @Override
    public final boolean H() {
        co6 co6Var = this.x2;
        if (!co6Var.d0() && co6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void J0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        co6 co6Var = this.x2;
        co6Var.w = sparseArray;
        c61 c61Var = co6Var.O;
        if (c61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            c61Var.setEnabled(z);
            co6Var.O.c(size, true);
            if (co6Var.S.getClosestTab() == 8) {
                co6Var.O.i(nd6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void R0(boolean z) {
        co6 co6Var = this.x2;
        hm.y2(co6Var.getParentActivity(), co6.a0(co6Var));
    }

    @Override
    public final void S0() {
        super.S0();
        this.x2.f0();
    }

    @Override
    public final void T0(float f) {
        int i;
        co6 co6Var = this.x2;
        if (co6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        hl6 hl6Var = co6Var.K;
        if (hl6Var != null && co6Var.M != i) {
            co6Var.M = i;
            hl6Var.r(co6Var.L[i], true);
        }
        co6Var.g0(true);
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
        co6 co6Var = this.x2;
        if (co6Var.a == 0 && co6Var.e == co6Var.getUserConfig().e() && co6Var.f == 0) {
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
            co6 co6Var = this.x2;
            if (co6Var.d0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            fn0 fn0Var = co6Var.P;
            if (fn0Var != null) {
                fn0Var.a(z, true);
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
