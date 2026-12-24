package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class kk2 extends k7f {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final qk2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public kk2(qk2 qk2Var) {
        this.m = qk2Var;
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
        qk2 qk2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= qk2Var.a1 && i2 < qk2Var.b1) {
            return ((TLObject) this.k.get(i - i3)).equals(qk2Var.J.get(i2 - qk2Var.a1));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= qk2Var.X0 && i2 < qk2Var.Y0) {
            return ((TLObject) this.l.get(i - i4)).equals(qk2Var.K.get(i2 - qk2Var.X0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= qk2Var.H0 && i2 < qk2Var.I0) {
            return ((TLObject) this.j.get(i - i5)).equals(qk2Var.I.get(i2 - qk2Var.H0));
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
        qk2 qk2Var = this.m;
        f(1, qk2Var.y0, sparseIntArray);
        f(2, qk2Var.C0, sparseIntArray);
        f(3, qk2Var.D0, sparseIntArray);
        f(4, qk2Var.F0, sparseIntArray);
        f(5, qk2Var.G0, sparseIntArray);
        f(6, qk2Var.J0, sparseIntArray);
        f(7, qk2Var.K0, sparseIntArray);
        f(8, qk2Var.v0, sparseIntArray);
        f(9, qk2Var.w0, sparseIntArray);
        f(10, qk2Var.x0, sparseIntArray);
        f(11, qk2Var.e1, sparseIntArray);
        f(12, qk2Var.f1, sparseIntArray);
        f(13, qk2Var.V, sparseIntArray);
        f(14, qk2Var.W, sparseIntArray);
        f(15, qk2Var.X, sparseIntArray);
        f(16, qk2Var.h0, sparseIntArray);
        f(17, qk2Var.g0, sparseIntArray);
        f(18, qk2Var.i0, sparseIntArray);
        f(19, qk2Var.k0, sparseIntArray);
        f(20, qk2Var.p0, sparseIntArray);
        f(21, qk2Var.l0, sparseIntArray);
        f(22, qk2Var.m0, sparseIntArray);
        int i = 23;
        f(23, qk2Var.n0, sparseIntArray);
        if (qk2Var.x) {
            i = 24;
            f(24, qk2Var.o0, sparseIntArray);
        }
        f(i + 1, qk2Var.j0, sparseIntArray);
        f(i + 2, qk2Var.E0, sparseIntArray);
        f(i + 3, qk2Var.W0, sparseIntArray);
        f(i + 4, qk2Var.Z0, sparseIntArray);
        f(i + 5, qk2Var.c1, sparseIntArray);
        f(i + 6, qk2Var.Q0, sparseIntArray);
        f(i + 7, qk2Var.R0, sparseIntArray);
        f(i + 8, qk2Var.S0, sparseIntArray);
        f(i + 9, qk2Var.T0, sparseIntArray);
        f(i + 10, qk2Var.V0, sparseIntArray);
        f(i + 11, qk2Var.U0, sparseIntArray);
        f(i + 12, qk2Var.d1, sparseIntArray);
        f(i + 13, qk2Var.i1, sparseIntArray);
        f(i + 14, qk2Var.j1, sparseIntArray);
        f(i + 15, qk2Var.k1, sparseIntArray);
        f(i + 16, qk2Var.l1, sparseIntArray);
        f(i + 17, qk2Var.m1, sparseIntArray);
        f(i + 18, qk2Var.q0, sparseIntArray);
        f(i + 19, qk2Var.r0, sparseIntArray);
        f(i + 20, qk2Var.s0, sparseIntArray);
        f(i + 21, qk2Var.t0, sparseIntArray);
        f(i + 22, qk2Var.u0, sparseIntArray);
    }
}
