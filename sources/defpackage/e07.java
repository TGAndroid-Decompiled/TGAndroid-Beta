package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class e07 extends a2b {
    public final f07 n2;

    public e07(f07 f07Var, Context context, long j, s1b s1bVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, f07 f07Var2, d07 d07Var, h8c h8cVar, ko0 ko0Var) {
        super(context, j, s1bVar, 0, null, chatFull, userFull, i, 0, f07Var2, d07Var, 0, h8cVar, ko0Var);
        this.n2 = f07Var;
    }

    @Override
    public final boolean I() {
        f07 f07Var = this.n2;
        if (!f07Var.k0() && f07Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void P0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        f07 f07Var = this.n2;
        f07Var.w = sparseArray;
        f81 f81Var = f07Var.R;
        if (f81Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            f81Var.setEnabled(z);
            f07Var.R.c(size, true);
            if (f07Var.V.getClosestTab() == 8) {
                f07Var.R.i(xo6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void X0(boolean z) {
        f07 f07Var = this.n2;
        cn.C2(f07Var.getParentActivity(), f07.h0(f07Var));
    }

    @Override
    public final void Y0() {
        super.Y0();
        this.n2.m0();
    }

    @Override
    public final void Z0(float f) {
        int i;
        f07 f07Var = this.n2;
        if (f07Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        uw6 uw6Var = f07Var.N;
        if (uw6Var != null && f07Var.P != i) {
            f07Var.P = i;
            uw6Var.r(f07Var.O[i], true);
        }
        f07Var.n0(true);
    }

    @Override
    public final int getInitialTab() {
        return this.n2.W;
    }

    @Override
    public final String getStoriesHashtag() {
        return this.n2.h;
    }

    @Override
    public final String getStoriesHashtagUsername() {
        return this.n2.n;
    }

    @Override
    public final boolean k0() {
        f07 f07Var = this.n2;
        if (f07Var.a == 0 && f07Var.e == f07Var.getUserConfig().e() && f07Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l0() {
        return this.n2.k0();
    }

    @Override
    public final boolean n0() {
        if (this.n2.a == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean q() {
        return !this.n2.k0();
    }

    @Override
    public final void r1(boolean z) {
        if (this.r1 != z) {
            super.r1(z);
            f07 f07Var = this.n2;
            if (f07Var.k0()) {
                if (z) {
                    x1(null);
                }
                this.C1 = z;
            }
            fp0 fp0Var = f07Var.S;
            if (fp0Var != null) {
                fp0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean y0() {
        return this.n2.k0();
    }
}
