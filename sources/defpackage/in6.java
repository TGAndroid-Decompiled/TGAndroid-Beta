package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class in6 extends sla {
    public final jn6 x2;

    public in6(jn6 jn6Var, Context context, long j, kla klaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, jn6 jn6Var2, hn6 hn6Var, kqb kqbVar, ll0 ll0Var) {
        super(context, j, klaVar, 0, null, chatFull, userFull, i, 0, jn6Var2, hn6Var, 0, kqbVar, ll0Var);
        this.x2 = jn6Var;
    }

    @Override
    public final boolean H() {
        jn6 jn6Var = this.x2;
        if (!jn6Var.b0() && jn6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void J0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        jn6 jn6Var = this.x2;
        jn6Var.w = sparseArray;
        d51 d51Var = jn6Var.O;
        if (d51Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            d51Var.setEnabled(z);
            jn6Var.O.c(size, true);
            if (jn6Var.S.getClosestTab() == 8) {
                jn6Var.O.i(sc6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void R0(boolean z) {
        jn6 jn6Var = this.x2;
        gl.z2(jn6Var.getParentActivity(), jn6.Y(jn6Var));
    }

    @Override
    public final void S0() {
        super.S0();
        this.x2.d0();
    }

    @Override
    public final void T0(float f) {
        int i;
        jn6 jn6Var = this.x2;
        if (jn6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        mk6 mk6Var = jn6Var.K;
        if (mk6Var != null && jn6Var.M != i) {
            jn6Var.M = i;
            mk6Var.r(jn6Var.L[i], true);
        }
        jn6Var.e0(true);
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
        jn6 jn6Var = this.x2;
        if (jn6Var.a == 0 && jn6Var.e == jn6Var.getUserConfig().e() && jn6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i0() {
        return this.x2.b0();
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
            jn6 jn6Var = this.x2;
            if (jn6Var.b0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            fm0 fm0Var = jn6Var.P;
            if (fm0Var != null) {
                fm0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean q() {
        return !this.x2.b0();
    }

    @Override
    public final boolean s0() {
        return this.x2.b0();
    }
}
