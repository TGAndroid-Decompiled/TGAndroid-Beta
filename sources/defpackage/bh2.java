package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class bh2 extends eme {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final hh2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public bh2(hh2 hh2Var) {
        this.m = hh2Var;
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
        hh2 hh2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= hh2Var.X0 && i2 < hh2Var.Y0) {
            return ((TLObject) this.k.get(i - i3)).equals(hh2Var.G.get(i2 - hh2Var.X0));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= hh2Var.U0 && i2 < hh2Var.V0) {
            return ((TLObject) this.l.get(i - i4)).equals(hh2Var.H.get(i2 - hh2Var.U0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= hh2Var.E0 && i2 < hh2Var.F0) {
            return ((TLObject) this.j.get(i - i5)).equals(hh2Var.F.get(i2 - hh2Var.E0));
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
        hh2 hh2Var = this.m;
        f(1, hh2Var.v0, sparseIntArray);
        f(2, hh2Var.z0, sparseIntArray);
        f(3, hh2Var.A0, sparseIntArray);
        f(4, hh2Var.C0, sparseIntArray);
        f(5, hh2Var.D0, sparseIntArray);
        f(6, hh2Var.G0, sparseIntArray);
        f(7, hh2Var.H0, sparseIntArray);
        f(8, hh2Var.s0, sparseIntArray);
        f(9, hh2Var.t0, sparseIntArray);
        f(10, hh2Var.u0, sparseIntArray);
        f(11, hh2Var.b1, sparseIntArray);
        f(12, hh2Var.c1, sparseIntArray);
        f(13, hh2Var.S, sparseIntArray);
        f(14, hh2Var.T, sparseIntArray);
        f(15, hh2Var.U, sparseIntArray);
        f(16, hh2Var.e0, sparseIntArray);
        f(17, hh2Var.d0, sparseIntArray);
        f(18, hh2Var.f0, sparseIntArray);
        f(19, hh2Var.h0, sparseIntArray);
        f(20, hh2Var.m0, sparseIntArray);
        f(21, hh2Var.i0, sparseIntArray);
        f(22, hh2Var.j0, sparseIntArray);
        int i = 23;
        f(23, hh2Var.k0, sparseIntArray);
        if (hh2Var.x) {
            i = 24;
            f(24, hh2Var.l0, sparseIntArray);
        }
        f(i + 1, hh2Var.g0, sparseIntArray);
        f(i + 2, hh2Var.B0, sparseIntArray);
        f(i + 3, hh2Var.T0, sparseIntArray);
        f(i + 4, hh2Var.W0, sparseIntArray);
        f(i + 5, hh2Var.Z0, sparseIntArray);
        f(i + 6, hh2Var.N0, sparseIntArray);
        f(i + 7, hh2Var.O0, sparseIntArray);
        f(i + 8, hh2Var.P0, sparseIntArray);
        f(i + 9, hh2Var.Q0, sparseIntArray);
        f(i + 10, hh2Var.S0, sparseIntArray);
        f(i + 11, hh2Var.R0, sparseIntArray);
        f(i + 12, hh2Var.a1, sparseIntArray);
        f(i + 13, hh2Var.f1, sparseIntArray);
        f(i + 14, hh2Var.g1, sparseIntArray);
        f(i + 15, hh2Var.h1, sparseIntArray);
        f(i + 16, hh2Var.i1, sparseIntArray);
        f(i + 17, hh2Var.j1, sparseIntArray);
        f(i + 18, hh2Var.n0, sparseIntArray);
        f(i + 19, hh2Var.o0, sparseIntArray);
        f(i + 20, hh2Var.p0, sparseIntArray);
        f(i + 21, hh2Var.q0, sparseIntArray);
        f(i + 22, hh2Var.r0, sparseIntArray);
    }
}
