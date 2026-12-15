package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class vs6 extends qsa {
    public final ws6 C2;

    public vs6(ws6 ws6Var, Context context, long j, isa isaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, ws6 ws6Var2, us6 us6Var, yxb yxbVar, tm0 tm0Var) {
        super(context, j, isaVar, 0, null, chatFull, userFull, i, 0, ws6Var2, us6Var, 0, yxbVar, tm0Var);
        this.C2 = ws6Var;
    }

    @Override
    public final boolean I() {
        ws6 ws6Var = this.C2;
        if (!ws6Var.e0() && ws6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        ws6 ws6Var = this.C2;
        ws6Var.w = sparseArray;
        o61 o61Var = ws6Var.O;
        if (o61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            o61Var.setEnabled(z);
            ws6Var.O.c(size, true);
            if (ws6Var.S.getClosestTab() == 8) {
                ws6Var.O.i(hi6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        ws6 ws6Var = this.C2;
        bm.B2(ws6Var.getParentActivity(), ws6.b0(ws6Var));
    }

    @Override
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override
    public final void X0(float f) {
        int i;
        ws6 ws6Var = this.C2;
        if (ws6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        aq6 aq6Var = ws6Var.K;
        if (aq6Var != null && ws6Var.M != i) {
            ws6Var.M = i;
            aq6Var.r(ws6Var.L[i], true);
        }
        ws6Var.h0(true);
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
        ws6 ws6Var = this.C2;
        if (ws6Var.a == 0 && ws6Var.e == ws6Var.getUserConfig().e() && ws6Var.f == 0) {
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
            ws6 ws6Var = this.C2;
            if (ws6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = ws6Var.P;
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
