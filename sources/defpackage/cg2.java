package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class cg2 extends zth {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final ig2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public cg2(ig2 ig2Var) {
        this.m = ig2Var;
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
        ig2 ig2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= ig2Var.a1 && i2 < ig2Var.b1) {
            return ((TLObject) this.k.get(i - i3)).equals(ig2Var.J.get(i2 - ig2Var.a1));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= ig2Var.X0 && i2 < ig2Var.Y0) {
            return ((TLObject) this.l.get(i - i4)).equals(ig2Var.K.get(i2 - ig2Var.X0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= ig2Var.H0 && i2 < ig2Var.I0) {
            return ((TLObject) this.j.get(i - i5)).equals(ig2Var.I.get(i2 - ig2Var.H0));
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
        ig2 ig2Var = this.m;
        f(1, ig2Var.y0, sparseIntArray);
        f(2, ig2Var.C0, sparseIntArray);
        f(3, ig2Var.D0, sparseIntArray);
        f(4, ig2Var.F0, sparseIntArray);
        f(5, ig2Var.G0, sparseIntArray);
        f(6, ig2Var.J0, sparseIntArray);
        f(7, ig2Var.K0, sparseIntArray);
        f(8, ig2Var.v0, sparseIntArray);
        f(9, ig2Var.w0, sparseIntArray);
        f(10, ig2Var.x0, sparseIntArray);
        f(11, ig2Var.e1, sparseIntArray);
        f(12, ig2Var.f1, sparseIntArray);
        f(13, ig2Var.V, sparseIntArray);
        f(14, ig2Var.W, sparseIntArray);
        f(15, ig2Var.X, sparseIntArray);
        f(16, ig2Var.h0, sparseIntArray);
        f(17, ig2Var.g0, sparseIntArray);
        f(18, ig2Var.i0, sparseIntArray);
        f(19, ig2Var.k0, sparseIntArray);
        f(20, ig2Var.p0, sparseIntArray);
        f(21, ig2Var.l0, sparseIntArray);
        f(22, ig2Var.m0, sparseIntArray);
        int i = 23;
        f(23, ig2Var.n0, sparseIntArray);
        if (ig2Var.x) {
            i = 24;
            f(24, ig2Var.o0, sparseIntArray);
        }
        f(i + 1, ig2Var.j0, sparseIntArray);
        f(i + 2, ig2Var.E0, sparseIntArray);
        f(i + 3, ig2Var.W0, sparseIntArray);
        f(i + 4, ig2Var.Z0, sparseIntArray);
        f(i + 5, ig2Var.c1, sparseIntArray);
        f(i + 6, ig2Var.Q0, sparseIntArray);
        f(i + 7, ig2Var.R0, sparseIntArray);
        f(i + 8, ig2Var.S0, sparseIntArray);
        f(i + 9, ig2Var.T0, sparseIntArray);
        f(i + 10, ig2Var.V0, sparseIntArray);
        f(i + 11, ig2Var.U0, sparseIntArray);
        f(i + 12, ig2Var.d1, sparseIntArray);
        f(i + 13, ig2Var.i1, sparseIntArray);
        f(i + 14, ig2Var.j1, sparseIntArray);
        f(i + 15, ig2Var.k1, sparseIntArray);
        f(i + 16, ig2Var.l1, sparseIntArray);
        f(i + 17, ig2Var.m1, sparseIntArray);
        f(i + 18, ig2Var.q0, sparseIntArray);
        f(i + 19, ig2Var.r0, sparseIntArray);
        f(i + 20, ig2Var.s0, sparseIntArray);
        f(i + 21, ig2Var.t0, sparseIntArray);
        f(i + 22, ig2Var.u0, sparseIntArray);
    }
}
