package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class ip6 extends foa {
    public final jp6 x2;

    public ip6(jp6 jp6Var, Context context, long j, xna xnaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, jp6 jp6Var2, hp6 hp6Var, atb atbVar, wl0 wl0Var) {
        super(context, j, xnaVar, 0, null, chatFull, userFull, i, 0, jp6Var2, hp6Var, 0, atbVar, wl0Var);
        this.x2 = jp6Var;
    }

    @Override
    public final boolean H() {
        jp6 jp6Var = this.x2;
        if (!jp6Var.d0() && jp6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void J0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        jp6 jp6Var = this.x2;
        jp6Var.w = sparseArray;
        o51 o51Var = jp6Var.O;
        if (o51Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            o51Var.setEnabled(z);
            jp6Var.O.c(size, true);
            if (jp6Var.S.getClosestTab() == 8) {
                jp6Var.O.i(ue6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void R0(boolean z) {
        jp6 jp6Var = this.x2;
        gl.z2(jp6Var.getParentActivity(), jp6.a0(jp6Var));
    }

    @Override
    public final void S0() {
        super.S0();
        this.x2.f0();
    }

    @Override
    public final void T0(float f) {
        int i;
        jp6 jp6Var = this.x2;
        if (jp6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        nm6 nm6Var = jp6Var.K;
        if (nm6Var != null && jp6Var.M != i) {
            jp6Var.M = i;
            nm6Var.r(jp6Var.L[i], true);
        }
        jp6Var.g0(true);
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
        jp6 jp6Var = this.x2;
        if (jp6Var.a == 0 && jp6Var.e == jp6Var.getUserConfig().e() && jp6Var.f == 0) {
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
            jp6 jp6Var = this.x2;
            if (jp6Var.d0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            qm0 qm0Var = jp6Var.P;
            if (qm0Var != null) {
                qm0Var.a(z, true);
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
