package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class pz6 extends a1b {
    public final qz6 n2;

    public pz6(qz6 qz6Var, Context context, long j, s0b s0bVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, qz6 qz6Var2, oz6 oz6Var, z6c z6cVar, jo0 jo0Var) {
        super(context, j, s0bVar, 0, null, chatFull, userFull, i, 0, qz6Var2, oz6Var, 0, z6cVar, jo0Var);
        this.n2 = qz6Var;
    }

    @Override
    public final boolean I() {
        qz6 qz6Var = this.n2;
        if (!qz6Var.k0() && qz6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void P0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        qz6 qz6Var = this.n2;
        qz6Var.w = sparseArray;
        d81 d81Var = qz6Var.R;
        if (d81Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            d81Var.setEnabled(z);
            qz6Var.R.c(size, true);
            if (qz6Var.V.getClosestTab() == 8) {
                qz6Var.R.i(uo6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void X0(boolean z) {
        qz6 qz6Var = this.n2;
        cn.C2(qz6Var.getParentActivity(), qz6.h0(qz6Var));
    }

    @Override
    public final void Y0() {
        super.Y0();
        this.n2.m0();
    }

    @Override
    public final void Z0(float f) {
        int i;
        qz6 qz6Var = this.n2;
        if (qz6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        rw6 rw6Var = qz6Var.N;
        if (rw6Var != null && qz6Var.P != i) {
            qz6Var.P = i;
            rw6Var.r(qz6Var.O[i], true);
        }
        qz6Var.n0(true);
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
        qz6 qz6Var = this.n2;
        if (qz6Var.a == 0 && qz6Var.e == qz6Var.getUserConfig().e() && qz6Var.f == 0) {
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
            qz6 qz6Var = this.n2;
            if (qz6Var.k0()) {
                if (z) {
                    x1(null);
                }
                this.C1 = z;
            }
            ep0 ep0Var = qz6Var.S;
            if (ep0Var != null) {
                ep0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean y0() {
        return this.n2.k0();
    }
}
