package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class th2 extends xre {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final zh2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public th2(zh2 zh2Var) {
        this.m = zh2Var;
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
        zh2 zh2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= zh2Var.X0 && i2 < zh2Var.Y0) {
            return ((TLObject) this.k.get(i - i3)).equals(zh2Var.G.get(i2 - zh2Var.X0));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= zh2Var.U0 && i2 < zh2Var.V0) {
            return ((TLObject) this.l.get(i - i4)).equals(zh2Var.H.get(i2 - zh2Var.U0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= zh2Var.E0 && i2 < zh2Var.F0) {
            return ((TLObject) this.j.get(i - i5)).equals(zh2Var.F.get(i2 - zh2Var.E0));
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
        zh2 zh2Var = this.m;
        f(1, zh2Var.v0, sparseIntArray);
        f(2, zh2Var.z0, sparseIntArray);
        f(3, zh2Var.A0, sparseIntArray);
        f(4, zh2Var.C0, sparseIntArray);
        f(5, zh2Var.D0, sparseIntArray);
        f(6, zh2Var.G0, sparseIntArray);
        f(7, zh2Var.H0, sparseIntArray);
        f(8, zh2Var.s0, sparseIntArray);
        f(9, zh2Var.t0, sparseIntArray);
        f(10, zh2Var.u0, sparseIntArray);
        f(11, zh2Var.b1, sparseIntArray);
        f(12, zh2Var.c1, sparseIntArray);
        f(13, zh2Var.S, sparseIntArray);
        f(14, zh2Var.T, sparseIntArray);
        f(15, zh2Var.U, sparseIntArray);
        f(16, zh2Var.e0, sparseIntArray);
        f(17, zh2Var.d0, sparseIntArray);
        f(18, zh2Var.f0, sparseIntArray);
        f(19, zh2Var.h0, sparseIntArray);
        f(20, zh2Var.m0, sparseIntArray);
        f(21, zh2Var.i0, sparseIntArray);
        f(22, zh2Var.j0, sparseIntArray);
        int i = 23;
        f(23, zh2Var.k0, sparseIntArray);
        if (zh2Var.x) {
            i = 24;
            f(24, zh2Var.l0, sparseIntArray);
        }
        f(i + 1, zh2Var.g0, sparseIntArray);
        f(i + 2, zh2Var.B0, sparseIntArray);
        f(i + 3, zh2Var.T0, sparseIntArray);
        f(i + 4, zh2Var.W0, sparseIntArray);
        f(i + 5, zh2Var.Z0, sparseIntArray);
        f(i + 6, zh2Var.N0, sparseIntArray);
        f(i + 7, zh2Var.O0, sparseIntArray);
        f(i + 8, zh2Var.P0, sparseIntArray);
        f(i + 9, zh2Var.Q0, sparseIntArray);
        f(i + 10, zh2Var.S0, sparseIntArray);
        f(i + 11, zh2Var.R0, sparseIntArray);
        f(i + 12, zh2Var.a1, sparseIntArray);
        f(i + 13, zh2Var.f1, sparseIntArray);
        f(i + 14, zh2Var.g1, sparseIntArray);
        f(i + 15, zh2Var.h1, sparseIntArray);
        f(i + 16, zh2Var.i1, sparseIntArray);
        f(i + 17, zh2Var.j1, sparseIntArray);
        f(i + 18, zh2Var.n0, sparseIntArray);
        f(i + 19, zh2Var.o0, sparseIntArray);
        f(i + 20, zh2Var.p0, sparseIntArray);
        f(i + 21, zh2Var.q0, sparseIntArray);
        f(i + 22, zh2Var.r0, sparseIntArray);
    }
}
