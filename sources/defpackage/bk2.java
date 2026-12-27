package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class bk2 extends uqg {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final hk2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public bk2(hk2 hk2Var) {
        this.m = hk2Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override
    public final boolean a(int i, int i2) {
        if (b(i, i2) && this.m.G0 != i2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(int i, int i2) {
        int i3 = this.h;
        hk2 hk2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= hk2Var.a1 && i2 < hk2Var.b1) {
            return ((TLObject) this.k.get(i - i3)).equals(hk2Var.J.get(i2 - hk2Var.a1));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= hk2Var.X0 && i2 < hk2Var.Y0) {
            return ((TLObject) this.l.get(i - i4)).equals(hk2Var.K.get(i2 - hk2Var.X0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= hk2Var.H0 && i2 < hk2Var.I0) {
            return ((TLObject) this.j.get(i - i5)).equals(hk2Var.I.get(i2 - hk2Var.H0));
        }
        if (this.b.get(i) == this.c.get(i2)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.m.g1;
    }

    @Override
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        hk2 hk2Var = this.m;
        f(1, hk2Var.y0, sparseIntArray);
        f(2, hk2Var.C0, sparseIntArray);
        f(3, hk2Var.D0, sparseIntArray);
        f(4, hk2Var.F0, sparseIntArray);
        f(5, hk2Var.G0, sparseIntArray);
        f(6, hk2Var.J0, sparseIntArray);
        f(7, hk2Var.K0, sparseIntArray);
        f(8, hk2Var.v0, sparseIntArray);
        f(9, hk2Var.w0, sparseIntArray);
        f(10, hk2Var.x0, sparseIntArray);
        f(11, hk2Var.e1, sparseIntArray);
        f(12, hk2Var.f1, sparseIntArray);
        f(13, hk2Var.V, sparseIntArray);
        f(14, hk2Var.W, sparseIntArray);
        f(15, hk2Var.X, sparseIntArray);
        f(16, hk2Var.h0, sparseIntArray);
        f(17, hk2Var.g0, sparseIntArray);
        f(18, hk2Var.i0, sparseIntArray);
        f(19, hk2Var.k0, sparseIntArray);
        f(20, hk2Var.p0, sparseIntArray);
        f(21, hk2Var.l0, sparseIntArray);
        f(22, hk2Var.m0, sparseIntArray);
        int i = 23;
        f(23, hk2Var.n0, sparseIntArray);
        if (hk2Var.x) {
            i = 24;
            f(24, hk2Var.o0, sparseIntArray);
        }
        f(i + 1, hk2Var.j0, sparseIntArray);
        f(i + 2, hk2Var.E0, sparseIntArray);
        f(i + 3, hk2Var.W0, sparseIntArray);
        f(i + 4, hk2Var.Z0, sparseIntArray);
        f(i + 5, hk2Var.c1, sparseIntArray);
        f(i + 6, hk2Var.Q0, sparseIntArray);
        f(i + 7, hk2Var.R0, sparseIntArray);
        f(i + 8, hk2Var.S0, sparseIntArray);
        f(i + 9, hk2Var.T0, sparseIntArray);
        f(i + 10, hk2Var.V0, sparseIntArray);
        f(i + 11, hk2Var.U0, sparseIntArray);
        f(i + 12, hk2Var.d1, sparseIntArray);
        f(i + 13, hk2Var.i1, sparseIntArray);
        f(i + 14, hk2Var.j1, sparseIntArray);
        f(i + 15, hk2Var.k1, sparseIntArray);
        f(i + 16, hk2Var.l1, sparseIntArray);
        f(i + 17, hk2Var.m1, sparseIntArray);
        f(i + 18, hk2Var.q0, sparseIntArray);
        f(i + 19, hk2Var.r0, sparseIntArray);
        f(i + 20, hk2Var.s0, sparseIntArray);
        f(i + 21, hk2Var.t0, sparseIntArray);
        f(i + 22, hk2Var.u0, sparseIntArray);
    }
}
