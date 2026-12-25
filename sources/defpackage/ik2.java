package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class ik2 extends f6f {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final ok2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public ik2(ok2 ok2Var) {
        this.m = ok2Var;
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
        ok2 ok2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= ok2Var.a1 && i2 < ok2Var.b1) {
            return ((TLObject) this.k.get(i - i3)).equals(ok2Var.J.get(i2 - ok2Var.a1));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= ok2Var.X0 && i2 < ok2Var.Y0) {
            return ((TLObject) this.l.get(i - i4)).equals(ok2Var.K.get(i2 - ok2Var.X0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= ok2Var.H0 && i2 < ok2Var.I0) {
            return ((TLObject) this.j.get(i - i5)).equals(ok2Var.I.get(i2 - ok2Var.H0));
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
        ok2 ok2Var = this.m;
        f(1, ok2Var.y0, sparseIntArray);
        f(2, ok2Var.C0, sparseIntArray);
        f(3, ok2Var.D0, sparseIntArray);
        f(4, ok2Var.F0, sparseIntArray);
        f(5, ok2Var.G0, sparseIntArray);
        f(6, ok2Var.J0, sparseIntArray);
        f(7, ok2Var.K0, sparseIntArray);
        f(8, ok2Var.v0, sparseIntArray);
        f(9, ok2Var.w0, sparseIntArray);
        f(10, ok2Var.x0, sparseIntArray);
        f(11, ok2Var.e1, sparseIntArray);
        f(12, ok2Var.f1, sparseIntArray);
        f(13, ok2Var.V, sparseIntArray);
        f(14, ok2Var.W, sparseIntArray);
        f(15, ok2Var.X, sparseIntArray);
        f(16, ok2Var.h0, sparseIntArray);
        f(17, ok2Var.g0, sparseIntArray);
        f(18, ok2Var.i0, sparseIntArray);
        f(19, ok2Var.k0, sparseIntArray);
        f(20, ok2Var.p0, sparseIntArray);
        f(21, ok2Var.l0, sparseIntArray);
        f(22, ok2Var.m0, sparseIntArray);
        int i = 23;
        f(23, ok2Var.n0, sparseIntArray);
        if (ok2Var.x) {
            i = 24;
            f(24, ok2Var.o0, sparseIntArray);
        }
        f(i + 1, ok2Var.j0, sparseIntArray);
        f(i + 2, ok2Var.E0, sparseIntArray);
        f(i + 3, ok2Var.W0, sparseIntArray);
        f(i + 4, ok2Var.Z0, sparseIntArray);
        f(i + 5, ok2Var.c1, sparseIntArray);
        f(i + 6, ok2Var.Q0, sparseIntArray);
        f(i + 7, ok2Var.R0, sparseIntArray);
        f(i + 8, ok2Var.S0, sparseIntArray);
        f(i + 9, ok2Var.T0, sparseIntArray);
        f(i + 10, ok2Var.V0, sparseIntArray);
        f(i + 11, ok2Var.U0, sparseIntArray);
        f(i + 12, ok2Var.d1, sparseIntArray);
        f(i + 13, ok2Var.i1, sparseIntArray);
        f(i + 14, ok2Var.j1, sparseIntArray);
        f(i + 15, ok2Var.k1, sparseIntArray);
        f(i + 16, ok2Var.l1, sparseIntArray);
        f(i + 17, ok2Var.m1, sparseIntArray);
        f(i + 18, ok2Var.q0, sparseIntArray);
        f(i + 19, ok2Var.r0, sparseIntArray);
        f(i + 20, ok2Var.s0, sparseIntArray);
        f(i + 21, ok2Var.t0, sparseIntArray);
        f(i + 22, ok2Var.u0, sparseIntArray);
    }
}
