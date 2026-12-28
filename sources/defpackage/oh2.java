package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class oh2 extends uhh {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final uh2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public oh2(uh2 uh2Var) {
        this.m = uh2Var;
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
        uh2 uh2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= uh2Var.a1 && i2 < uh2Var.b1) {
            return ((TLObject) this.k.get(i - i3)).equals(uh2Var.J.get(i2 - uh2Var.a1));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= uh2Var.X0 && i2 < uh2Var.Y0) {
            return ((TLObject) this.l.get(i - i4)).equals(uh2Var.K.get(i2 - uh2Var.X0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= uh2Var.H0 && i2 < uh2Var.I0) {
            return ((TLObject) this.j.get(i - i5)).equals(uh2Var.I.get(i2 - uh2Var.H0));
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
        uh2 uh2Var = this.m;
        f(1, uh2Var.y0, sparseIntArray);
        f(2, uh2Var.C0, sparseIntArray);
        f(3, uh2Var.D0, sparseIntArray);
        f(4, uh2Var.F0, sparseIntArray);
        f(5, uh2Var.G0, sparseIntArray);
        f(6, uh2Var.J0, sparseIntArray);
        f(7, uh2Var.K0, sparseIntArray);
        f(8, uh2Var.v0, sparseIntArray);
        f(9, uh2Var.w0, sparseIntArray);
        f(10, uh2Var.x0, sparseIntArray);
        f(11, uh2Var.e1, sparseIntArray);
        f(12, uh2Var.f1, sparseIntArray);
        f(13, uh2Var.V, sparseIntArray);
        f(14, uh2Var.W, sparseIntArray);
        f(15, uh2Var.X, sparseIntArray);
        f(16, uh2Var.h0, sparseIntArray);
        f(17, uh2Var.g0, sparseIntArray);
        f(18, uh2Var.i0, sparseIntArray);
        f(19, uh2Var.k0, sparseIntArray);
        f(20, uh2Var.p0, sparseIntArray);
        f(21, uh2Var.l0, sparseIntArray);
        f(22, uh2Var.m0, sparseIntArray);
        int i = 23;
        f(23, uh2Var.n0, sparseIntArray);
        if (uh2Var.x) {
            i = 24;
            f(24, uh2Var.o0, sparseIntArray);
        }
        f(i + 1, uh2Var.j0, sparseIntArray);
        f(i + 2, uh2Var.E0, sparseIntArray);
        f(i + 3, uh2Var.W0, sparseIntArray);
        f(i + 4, uh2Var.Z0, sparseIntArray);
        f(i + 5, uh2Var.c1, sparseIntArray);
        f(i + 6, uh2Var.Q0, sparseIntArray);
        f(i + 7, uh2Var.R0, sparseIntArray);
        f(i + 8, uh2Var.S0, sparseIntArray);
        f(i + 9, uh2Var.T0, sparseIntArray);
        f(i + 10, uh2Var.V0, sparseIntArray);
        f(i + 11, uh2Var.U0, sparseIntArray);
        f(i + 12, uh2Var.d1, sparseIntArray);
        f(i + 13, uh2Var.i1, sparseIntArray);
        f(i + 14, uh2Var.j1, sparseIntArray);
        f(i + 15, uh2Var.k1, sparseIntArray);
        f(i + 16, uh2Var.l1, sparseIntArray);
        f(i + 17, uh2Var.m1, sparseIntArray);
        f(i + 18, uh2Var.q0, sparseIntArray);
        f(i + 19, uh2Var.r0, sparseIntArray);
        f(i + 20, uh2Var.s0, sparseIntArray);
        f(i + 21, uh2Var.t0, sparseIntArray);
        f(i + 22, uh2Var.u0, sparseIntArray);
    }
}
