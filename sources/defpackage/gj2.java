package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class gj2 extends x4f {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final mj2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public gj2(mj2 mj2Var) {
        this.m = mj2Var;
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
        mj2 mj2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= mj2Var.a1 && i2 < mj2Var.b1) {
            return ((TLObject) this.k.get(i - i3)).equals(mj2Var.J.get(i2 - mj2Var.a1));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= mj2Var.X0 && i2 < mj2Var.Y0) {
            return ((TLObject) this.l.get(i - i4)).equals(mj2Var.K.get(i2 - mj2Var.X0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= mj2Var.H0 && i2 < mj2Var.I0) {
            return ((TLObject) this.j.get(i - i5)).equals(mj2Var.I.get(i2 - mj2Var.H0));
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
        mj2 mj2Var = this.m;
        f(1, mj2Var.y0, sparseIntArray);
        f(2, mj2Var.C0, sparseIntArray);
        f(3, mj2Var.D0, sparseIntArray);
        f(4, mj2Var.F0, sparseIntArray);
        f(5, mj2Var.G0, sparseIntArray);
        f(6, mj2Var.J0, sparseIntArray);
        f(7, mj2Var.K0, sparseIntArray);
        f(8, mj2Var.v0, sparseIntArray);
        f(9, mj2Var.w0, sparseIntArray);
        f(10, mj2Var.x0, sparseIntArray);
        f(11, mj2Var.e1, sparseIntArray);
        f(12, mj2Var.f1, sparseIntArray);
        f(13, mj2Var.V, sparseIntArray);
        f(14, mj2Var.W, sparseIntArray);
        f(15, mj2Var.X, sparseIntArray);
        f(16, mj2Var.h0, sparseIntArray);
        f(17, mj2Var.g0, sparseIntArray);
        f(18, mj2Var.i0, sparseIntArray);
        f(19, mj2Var.k0, sparseIntArray);
        f(20, mj2Var.p0, sparseIntArray);
        f(21, mj2Var.l0, sparseIntArray);
        f(22, mj2Var.m0, sparseIntArray);
        int i = 23;
        f(23, mj2Var.n0, sparseIntArray);
        if (mj2Var.x) {
            i = 24;
            f(24, mj2Var.o0, sparseIntArray);
        }
        f(i + 1, mj2Var.j0, sparseIntArray);
        f(i + 2, mj2Var.E0, sparseIntArray);
        f(i + 3, mj2Var.W0, sparseIntArray);
        f(i + 4, mj2Var.Z0, sparseIntArray);
        f(i + 5, mj2Var.c1, sparseIntArray);
        f(i + 6, mj2Var.Q0, sparseIntArray);
        f(i + 7, mj2Var.R0, sparseIntArray);
        f(i + 8, mj2Var.S0, sparseIntArray);
        f(i + 9, mj2Var.T0, sparseIntArray);
        f(i + 10, mj2Var.V0, sparseIntArray);
        f(i + 11, mj2Var.U0, sparseIntArray);
        f(i + 12, mj2Var.d1, sparseIntArray);
        f(i + 13, mj2Var.i1, sparseIntArray);
        f(i + 14, mj2Var.j1, sparseIntArray);
        f(i + 15, mj2Var.k1, sparseIntArray);
        f(i + 16, mj2Var.l1, sparseIntArray);
        f(i + 17, mj2Var.m1, sparseIntArray);
        f(i + 18, mj2Var.q0, sparseIntArray);
        f(i + 19, mj2Var.r0, sparseIntArray);
        f(i + 20, mj2Var.s0, sparseIntArray);
        f(i + 21, mj2Var.t0, sparseIntArray);
        f(i + 22, mj2Var.u0, sparseIntArray);
    }
}
