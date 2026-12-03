package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class lh2 extends rpe {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final rh2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public lh2(rh2 rh2Var) {
        this.m = rh2Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override
    public final boolean a(int i, int i2) {
        if (b(i, i2) && this.m.D0 != i2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(int i, int i2) {
        int i3 = this.h;
        rh2 rh2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= rh2Var.X0 && i2 < rh2Var.Y0) {
            return ((TLObject) this.k.get(i - i3)).equals(rh2Var.G.get(i2 - rh2Var.X0));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= rh2Var.U0 && i2 < rh2Var.V0) {
            return ((TLObject) this.l.get(i - i4)).equals(rh2Var.H.get(i2 - rh2Var.U0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= rh2Var.E0 && i2 < rh2Var.F0) {
            return ((TLObject) this.j.get(i - i5)).equals(rh2Var.F.get(i2 - rh2Var.E0));
        }
        if (this.b.get(i) == this.c.get(i2)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.m.d1;
    }

    @Override
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        rh2 rh2Var = this.m;
        f(1, rh2Var.v0, sparseIntArray);
        f(2, rh2Var.z0, sparseIntArray);
        f(3, rh2Var.A0, sparseIntArray);
        f(4, rh2Var.C0, sparseIntArray);
        f(5, rh2Var.D0, sparseIntArray);
        f(6, rh2Var.G0, sparseIntArray);
        f(7, rh2Var.H0, sparseIntArray);
        f(8, rh2Var.s0, sparseIntArray);
        f(9, rh2Var.t0, sparseIntArray);
        f(10, rh2Var.u0, sparseIntArray);
        f(11, rh2Var.b1, sparseIntArray);
        f(12, rh2Var.c1, sparseIntArray);
        f(13, rh2Var.S, sparseIntArray);
        f(14, rh2Var.T, sparseIntArray);
        f(15, rh2Var.U, sparseIntArray);
        f(16, rh2Var.e0, sparseIntArray);
        f(17, rh2Var.d0, sparseIntArray);
        f(18, rh2Var.f0, sparseIntArray);
        f(19, rh2Var.h0, sparseIntArray);
        f(20, rh2Var.m0, sparseIntArray);
        f(21, rh2Var.i0, sparseIntArray);
        f(22, rh2Var.j0, sparseIntArray);
        int i = 23;
        f(23, rh2Var.k0, sparseIntArray);
        if (rh2Var.x) {
            i = 24;
            f(24, rh2Var.l0, sparseIntArray);
        }
        f(i + 1, rh2Var.g0, sparseIntArray);
        f(i + 2, rh2Var.B0, sparseIntArray);
        f(i + 3, rh2Var.T0, sparseIntArray);
        f(i + 4, rh2Var.W0, sparseIntArray);
        f(i + 5, rh2Var.Z0, sparseIntArray);
        f(i + 6, rh2Var.N0, sparseIntArray);
        f(i + 7, rh2Var.O0, sparseIntArray);
        f(i + 8, rh2Var.P0, sparseIntArray);
        f(i + 9, rh2Var.Q0, sparseIntArray);
        f(i + 10, rh2Var.S0, sparseIntArray);
        f(i + 11, rh2Var.R0, sparseIntArray);
        f(i + 12, rh2Var.a1, sparseIntArray);
        f(i + 13, rh2Var.f1, sparseIntArray);
        f(i + 14, rh2Var.g1, sparseIntArray);
        f(i + 15, rh2Var.h1, sparseIntArray);
        f(i + 16, rh2Var.i1, sparseIntArray);
        f(i + 17, rh2Var.j1, sparseIntArray);
        f(i + 18, rh2Var.n0, sparseIntArray);
        f(i + 19, rh2Var.o0, sparseIntArray);
        f(i + 20, rh2Var.p0, sparseIntArray);
        f(i + 21, rh2Var.q0, sparseIntArray);
        f(i + 22, rh2Var.r0, sparseIntArray);
    }
}
