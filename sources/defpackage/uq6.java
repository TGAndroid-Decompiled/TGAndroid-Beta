package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class uq6 extends oqa {
    public final vq6 C2;

    public uq6(vq6 vq6Var, Context context, long j, gqa gqaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, vq6 vq6Var2, tq6 tq6Var, nvb nvbVar, nm0 nm0Var) {
        super(context, j, gqaVar, 0, null, chatFull, userFull, i, 0, vq6Var2, tq6Var, 0, nvbVar, nm0Var);
        this.C2 = vq6Var;
    }

    @Override
    public final boolean I() {
        vq6 vq6Var = this.C2;
        if (!vq6Var.d0() && vq6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        vq6 vq6Var = this.C2;
        vq6Var.w = sparseArray;
        g61 g61Var = vq6Var.O;
        if (g61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            g61Var.setEnabled(z);
            vq6Var.O.c(size, true);
            if (vq6Var.S.getClosestTab() == 8) {
                vq6Var.O.i(fg6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        vq6 vq6Var = this.C2;
        ul.A2(vq6Var.getParentActivity(), vq6.a0(vq6Var));
    }

    @Override
    public final void W0() {
        super.W0();
        this.C2.f0();
    }

    @Override
    public final void X0(float f) {
        int i;
        vq6 vq6Var = this.C2;
        if (vq6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        yn6 yn6Var = vq6Var.K;
        if (yn6Var != null && vq6Var.M != i) {
            vq6Var.M = i;
            yn6Var.r(vq6Var.L[i], true);
        }
        vq6Var.g0(true);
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
        vq6 vq6Var = this.C2;
        if (vq6Var.a == 0 && vq6Var.e == vq6Var.getUserConfig().e() && vq6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l0() {
        return this.C2.d0();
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
            vq6 vq6Var = this.C2;
            if (vq6Var.d0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            in0 in0Var = vq6Var.P;
            if (in0Var != null) {
                in0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean r() {
        return !this.C2.d0();
    }

    @Override
    public final boolean w0() {
        return this.C2.d0();
    }
}
