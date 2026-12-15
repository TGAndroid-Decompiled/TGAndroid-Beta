package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class ts6 extends nsa {
    public final us6 C2;

    public ts6(us6 us6Var, Context context, long j, fsa fsaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, us6 us6Var2, ss6 ss6Var, rxb rxbVar, tm0 tm0Var) {
        super(context, j, fsaVar, 0, null, chatFull, userFull, i, 0, us6Var2, ss6Var, 0, rxbVar, tm0Var);
        this.C2 = us6Var;
    }

    @Override
    public final boolean I() {
        us6 us6Var = this.C2;
        if (!us6Var.e0() && us6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        us6 us6Var = this.C2;
        us6Var.w = sparseArray;
        o61 o61Var = us6Var.O;
        if (o61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            o61Var.setEnabled(z);
            us6Var.O.c(size, true);
            if (us6Var.S.getClosestTab() == 8) {
                us6Var.O.i(fi6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        us6 us6Var = this.C2;
        bm.B2(us6Var.getParentActivity(), us6.b0(us6Var));
    }

    @Override
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override
    public final void X0(float f) {
        int i;
        us6 us6Var = this.C2;
        if (us6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        yp6 yp6Var = us6Var.K;
        if (yp6Var != null && us6Var.M != i) {
            us6Var.M = i;
            yp6Var.r(us6Var.L[i], true);
        }
        us6Var.h0(true);
    }

    @Override
    public final int getInitialTab() {
        return this.C2.T;
    }

    @Override
    public final String getStoriesHashtag() {
        return this.C2.h;
    }

    @Override
    public final String getStoriesHashtagUsername() {
        return this.C2.n;
    }

    @Override
    public final boolean k0() {
        us6 us6Var = this.C2;
        if (us6Var.a == 0 && us6Var.e == us6Var.getUserConfig().e() && us6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l0() {
        return this.C2.e0();
    }

    @Override
    public final boolean n0() {
        if (this.C2.a == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            us6 us6Var = this.C2;
            if (us6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = us6Var.P;
            if (on0Var != null) {
                on0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean s() {
        return !this.C2.e0();
    }

    @Override
    public final boolean w0() {
        return this.C2.e0();
    }
}
