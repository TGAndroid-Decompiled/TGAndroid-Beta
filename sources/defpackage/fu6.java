package defpackage;

import android.content.Context;
import android.util.SparseArray;
public final class fu6 extends nsa {
    public final gu6 n2;

    public fu6(gu6 gu6Var, Context context, long j, gsa gsaVar, dxb dxbVar, l2d l2dVar, int i, gu6 gu6Var2, eu6 eu6Var, ule uleVar, kn0 kn0Var) {
        super(context, j, gsaVar, 0, null, dxbVar, l2dVar, i, 0, gu6Var2, eu6Var, 0, uleVar, kn0Var);
        this.n2 = gu6Var;
    }

    @Override
    public final boolean I() {
        gu6 gu6Var = this.n2;
        if (!gu6Var.l0() && gu6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void Q0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        gu6 gu6Var = this.n2;
        gu6Var.w = sparseArray;
        w61 w61Var = gu6Var.R;
        if (w61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            w61Var.setEnabled(z);
            gu6Var.R.c(size, true);
            if (gu6Var.V.getClosestTab() == 8) {
                gu6Var.R.i(fj6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void Y0(boolean z) {
        gu6 gu6Var = this.n2;
        nm.C2(gu6Var.getParentActivity(), gu6.i0(gu6Var));
    }

    @Override
    public final void Z0() {
        super.Z0();
        this.n2.n0();
    }

    @Override
    public final void a1(float f) {
        int i;
        gu6 gu6Var = this.n2;
        if (gu6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        ar6 ar6Var = gu6Var.N;
        if (ar6Var != null && gu6Var.P != i) {
            gu6Var.P = i;
            ar6Var.r(gu6Var.O[i], true);
        }
        gu6Var.o0(true);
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
    public final boolean l0() {
        gu6 gu6Var = this.n2;
        if (gu6Var.a == 0 && gu6Var.e == gu6Var.getUserConfig().e() && gu6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean m0() {
        return this.n2.l0();
    }

    @Override
    public final boolean o0() {
        if (this.n2.a == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean q() {
        return !this.n2.l0();
    }

    @Override
    public final void s1(boolean z) {
        if (this.r1 != z) {
            super.s1(z);
            gu6 gu6Var = this.n2;
            if (gu6Var.l0()) {
                if (z) {
                    y1(null);
                }
                this.C1 = z;
            }
            fo0 fo0Var = gu6Var.S;
            if (fo0Var != null) {
                fo0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean z0() {
        return this.n2.l0();
    }
}
