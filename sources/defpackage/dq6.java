package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class dq6 extends uoa {
    public final eq6 z2;

    public dq6(eq6 eq6Var, Context context, long j, moa moaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, eq6 eq6Var2, cq6 cq6Var, stb stbVar, jm0 jm0Var) {
        super(context, j, moaVar, 0, null, chatFull, userFull, i, 0, eq6Var2, cq6Var, 0, stbVar, jm0Var);
        this.z2 = eq6Var;
    }

    @Override
    public final boolean I() {
        eq6 eq6Var = this.z2;
        if (!eq6Var.d0() && eq6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        eq6 eq6Var = this.z2;
        eq6Var.w = sparseArray;
        b61 b61Var = eq6Var.O;
        if (b61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            b61Var.setEnabled(z);
            eq6Var.O.c(size, true);
            if (eq6Var.S.getClosestTab() == 8) {
                eq6Var.O.i(qf6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        eq6 eq6Var = this.z2;
        pl.A2(eq6Var.getParentActivity(), eq6.a0(eq6Var));
    }

    @Override
    public final void W0() {
        super.W0();
        this.z2.f0();
    }

    @Override
    public final void X0(float f) {
        int i;
        eq6 eq6Var = this.z2;
        if (eq6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        in6 in6Var = eq6Var.K;
        if (in6Var != null && eq6Var.M != i) {
            eq6Var.M = i;
            in6Var.r(eq6Var.L[i], true);
        }
        eq6Var.g0(true);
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
        eq6 eq6Var = this.z2;
        if (eq6Var.a == 0 && eq6Var.e == eq6Var.getUserConfig().e() && eq6Var.f == 0) {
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
            eq6 eq6Var = this.z2;
            if (eq6Var.d0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            dn0 dn0Var = eq6Var.P;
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
