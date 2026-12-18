package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class ty6 extends m0b {
    public final uy6 m2;

    public ty6(uy6 uy6Var, Context context, long j, e0b e0bVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, uy6 uy6Var2, sy6 sy6Var, f6c f6cVar, jn0 jn0Var) {
        super(context, j, e0bVar, 0, null, chatFull, userFull, i, 0, uy6Var2, sy6Var, 0, f6cVar, jn0Var);
        this.m2 = uy6Var;
    }

    @Override
    public final boolean H() {
        uy6 uy6Var = this.m2;
        if (!uy6Var.k0() && uy6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void O0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        uy6 uy6Var = this.m2;
        uy6Var.w = sparseArray;
        f71 f71Var = uy6Var.R;
        if (f71Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            f71Var.setEnabled(z);
            uy6Var.R.c(size, true);
            if (uy6Var.V.getClosestTab() == 8) {
                uy6Var.R.i(on6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void W0(boolean z) {
        uy6 uy6Var = this.m2;
        cm.B2(uy6Var.getParentActivity(), uy6.h0(uy6Var));
    }

    @Override
    public final void X0() {
        super.X0();
        this.m2.m0();
    }

    @Override
    public final void Y0(float f) {
        int i;
        uy6 uy6Var = this.m2;
        if (uy6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        kv6 kv6Var = uy6Var.N;
        if (kv6Var != null && uy6Var.P != i) {
            uy6Var.P = i;
            kv6Var.r(uy6Var.O[i], true);
        }
        uy6Var.n0(true);
    }

    @Override
    public final int getInitialTab() {
        return this.m2.W;
    }

    @Override
    public final String getStoriesHashtag() {
        return this.m2.h;
    }

    @Override
    public final String getStoriesHashtagUsername() {
        return this.m2.n;
    }

    @Override
    public final boolean j0() {
        uy6 uy6Var = this.m2;
        if (uy6Var.a == 0 && uy6Var.e == uy6Var.getUserConfig().e() && uy6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean k0() {
        return this.m2.k0();
    }

    @Override
    public final boolean m0() {
        if (this.m2.a == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean q() {
        return !this.m2.k0();
    }

    @Override
    public final void q1(boolean z) {
        if (this.p1 != z) {
            super.q1(z);
            uy6 uy6Var = this.m2;
            if (uy6Var.k0()) {
                if (z) {
                    w1(null);
                }
                this.A1 = z;
            }
            fo0 fo0Var = uy6Var.S;
            if (fo0Var != null) {
                fo0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean x0() {
        return this.m2.k0();
    }
}
