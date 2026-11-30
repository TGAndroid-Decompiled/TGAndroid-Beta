package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class fg2 extends lne {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final lg2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public fg2(lg2 lg2Var) {
        this.m = lg2Var;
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
        lg2 lg2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= lg2Var.X0 && i2 < lg2Var.Y0) {
            return ((TLObject) this.k.get(i - i3)).equals(lg2Var.G.get(i2 - lg2Var.X0));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= lg2Var.U0 && i2 < lg2Var.V0) {
            return ((TLObject) this.l.get(i - i4)).equals(lg2Var.H.get(i2 - lg2Var.U0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= lg2Var.E0 && i2 < lg2Var.F0) {
            return ((TLObject) this.j.get(i - i5)).equals(lg2Var.F.get(i2 - lg2Var.E0));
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
        lg2 lg2Var = this.m;
        f(1, lg2Var.v0, sparseIntArray);
        f(2, lg2Var.z0, sparseIntArray);
        f(3, lg2Var.A0, sparseIntArray);
        f(4, lg2Var.C0, sparseIntArray);
        f(5, lg2Var.D0, sparseIntArray);
        f(6, lg2Var.G0, sparseIntArray);
        f(7, lg2Var.H0, sparseIntArray);
        f(8, lg2Var.s0, sparseIntArray);
        f(9, lg2Var.t0, sparseIntArray);
        f(10, lg2Var.u0, sparseIntArray);
        f(11, lg2Var.b1, sparseIntArray);
        f(12, lg2Var.c1, sparseIntArray);
        f(13, lg2Var.S, sparseIntArray);
        f(14, lg2Var.T, sparseIntArray);
        f(15, lg2Var.U, sparseIntArray);
        f(16, lg2Var.e0, sparseIntArray);
        f(17, lg2Var.d0, sparseIntArray);
        f(18, lg2Var.f0, sparseIntArray);
        f(19, lg2Var.h0, sparseIntArray);
        f(20, lg2Var.m0, sparseIntArray);
        f(21, lg2Var.i0, sparseIntArray);
        f(22, lg2Var.j0, sparseIntArray);
        int i = 23;
        f(23, lg2Var.k0, sparseIntArray);
        if (lg2Var.x) {
            i = 24;
            f(24, lg2Var.l0, sparseIntArray);
        }
        f(i + 1, lg2Var.g0, sparseIntArray);
        f(i + 2, lg2Var.B0, sparseIntArray);
        f(i + 3, lg2Var.T0, sparseIntArray);
        f(i + 4, lg2Var.W0, sparseIntArray);
        f(i + 5, lg2Var.Z0, sparseIntArray);
        f(i + 6, lg2Var.N0, sparseIntArray);
        f(i + 7, lg2Var.O0, sparseIntArray);
        f(i + 8, lg2Var.P0, sparseIntArray);
        f(i + 9, lg2Var.Q0, sparseIntArray);
        f(i + 10, lg2Var.S0, sparseIntArray);
        f(i + 11, lg2Var.R0, sparseIntArray);
        f(i + 12, lg2Var.a1, sparseIntArray);
        f(i + 13, lg2Var.f1, sparseIntArray);
        f(i + 14, lg2Var.g1, sparseIntArray);
        f(i + 15, lg2Var.h1, sparseIntArray);
        f(i + 16, lg2Var.i1, sparseIntArray);
        f(i + 17, lg2Var.j1, sparseIntArray);
        f(i + 18, lg2Var.n0, sparseIntArray);
        f(i + 19, lg2Var.o0, sparseIntArray);
        f(i + 20, lg2Var.p0, sparseIntArray);
        f(i + 21, lg2Var.q0, sparseIntArray);
        f(i + 22, lg2Var.r0, sparseIntArray);
    }
}
