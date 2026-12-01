package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class jp6 extends eoa {
    public final kp6 x2;

    public jp6(kp6 kp6Var, Context context, long j, wna wnaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, kp6 kp6Var2, ip6 ip6Var, ysb ysbVar, wl0 wl0Var) {
        super(context, j, wnaVar, 0, null, chatFull, userFull, i, 0, kp6Var2, ip6Var, 0, ysbVar, wl0Var);
        this.x2 = kp6Var;
    }

    @Override
    public final boolean H() {
        kp6 kp6Var = this.x2;
        if (!kp6Var.c0() && kp6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void J0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        kp6 kp6Var = this.x2;
        kp6Var.w = sparseArray;
        o51 o51Var = kp6Var.O;
        if (o51Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            o51Var.setEnabled(z);
            kp6Var.O.c(size, true);
            if (kp6Var.S.getClosestTab() == 8) {
                kp6Var.O.i(ve6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void R0(boolean z) {
        kp6 kp6Var = this.x2;
        gl.z2(kp6Var.getParentActivity(), kp6.Z(kp6Var));
    }

    @Override
    public final void S0() {
        super.S0();
        this.x2.e0();
    }

    @Override
    public final void T0(float f) {
        int i;
        kp6 kp6Var = this.x2;
        if (kp6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        om6 om6Var = kp6Var.K;
        if (om6Var != null && kp6Var.M != i) {
            kp6Var.M = i;
            om6Var.r(kp6Var.L[i], true);
        }
        kp6Var.f0(true);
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
        kp6 kp6Var = this.x2;
        if (kp6Var.a == 0 && kp6Var.e == kp6Var.getUserConfig().e() && kp6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i0() {
        return this.x2.c0();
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
            kp6 kp6Var = this.x2;
            if (kp6Var.c0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            qm0 qm0Var = kp6Var.P;
            if (qm0Var != null) {
                qm0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean q() {
        return !this.x2.c0();
    }

    @Override
    public final boolean s0() {
        return this.x2.c0();
    }
}
