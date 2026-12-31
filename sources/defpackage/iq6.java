package defpackage;

import android.content.Context;
import android.util.SparseArray;
public final class iq6 extends tla {
    public final jq6 n2;

    public iq6(jq6 jq6Var, Context context, long j, nla nlaVar, lqb lqbVar, t8d t8dVar, int i, jq6 jq6Var2, bn3 bn3Var, wue wueVar, en0 en0Var) {
        super(context, j, nlaVar, 0, null, lqbVar, t8dVar, i, 0, jq6Var2, bn3Var, 0, wueVar, en0Var);
        this.n2 = jq6Var;
    }

    @Override
    public final boolean I() {
        jq6 jq6Var = this.n2;
        if (!jq6Var.k0() && jq6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void Q0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        jq6 jq6Var = this.n2;
        jq6Var.w = sparseArray;
        k61 k61Var = jq6Var.R;
        if (k61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            k61Var.setEnabled(z);
            jq6Var.R.c(size, true);
            if (jq6Var.V.getClosestTab() == 8) {
                jq6Var.R.i(rf6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void Y0(boolean z) {
        jq6 jq6Var = this.n2;
        pm.C2(jq6Var.getParentActivity(), jq6.f0(jq6Var));
    }

    @Override
    public final void Z0() {
        super.Z0();
        this.n2.m0();
    }

    @Override
    public final void a1(float f) {
        int i;
        jq6 jq6Var = this.n2;
        if (jq6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        jn6 jn6Var = jq6Var.N;
        if (jn6Var != null && jq6Var.P != i) {
            jq6Var.P = i;
            jn6Var.r(jq6Var.O[i], true);
        }
        jq6Var.n0(true);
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
        jq6 jq6Var = this.n2;
        if (jq6Var.a == 0 && jq6Var.e == jq6Var.getUserConfig().e() && jq6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean m0() {
        return this.n2.k0();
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
        return !this.n2.k0();
    }

    @Override
    public final void s1(boolean z) {
        if (this.r1 != z) {
            super.s1(z);
            jq6 jq6Var = this.n2;
            if (jq6Var.k0()) {
                if (z) {
                    y1(null);
                }
                this.C1 = z;
            }
            zn0 zn0Var = jq6Var.S;
            if (zn0Var != null) {
                zn0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean z0() {
        return this.n2.k0();
    }
}
