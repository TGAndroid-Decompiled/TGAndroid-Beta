package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class uh2 extends fse {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final ai2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public uh2(ai2 ai2Var) {
        this.m = ai2Var;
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
        ai2 ai2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= ai2Var.X0 && i2 < ai2Var.Y0) {
            return ((TLObject) this.k.get(i - i3)).equals(ai2Var.G.get(i2 - ai2Var.X0));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= ai2Var.U0 && i2 < ai2Var.V0) {
            return ((TLObject) this.l.get(i - i4)).equals(ai2Var.H.get(i2 - ai2Var.U0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= ai2Var.E0 && i2 < ai2Var.F0) {
            return ((TLObject) this.j.get(i - i5)).equals(ai2Var.F.get(i2 - ai2Var.E0));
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
        ai2 ai2Var = this.m;
        f(1, ai2Var.v0, sparseIntArray);
        f(2, ai2Var.z0, sparseIntArray);
        f(3, ai2Var.A0, sparseIntArray);
        f(4, ai2Var.C0, sparseIntArray);
        f(5, ai2Var.D0, sparseIntArray);
        f(6, ai2Var.G0, sparseIntArray);
        f(7, ai2Var.H0, sparseIntArray);
        f(8, ai2Var.s0, sparseIntArray);
        f(9, ai2Var.t0, sparseIntArray);
        f(10, ai2Var.u0, sparseIntArray);
        f(11, ai2Var.b1, sparseIntArray);
        f(12, ai2Var.c1, sparseIntArray);
        f(13, ai2Var.S, sparseIntArray);
        f(14, ai2Var.T, sparseIntArray);
        f(15, ai2Var.U, sparseIntArray);
        f(16, ai2Var.e0, sparseIntArray);
        f(17, ai2Var.d0, sparseIntArray);
        f(18, ai2Var.f0, sparseIntArray);
        f(19, ai2Var.h0, sparseIntArray);
        f(20, ai2Var.m0, sparseIntArray);
        f(21, ai2Var.i0, sparseIntArray);
        f(22, ai2Var.j0, sparseIntArray);
        int i = 23;
        f(23, ai2Var.k0, sparseIntArray);
        if (ai2Var.x) {
            i = 24;
            f(24, ai2Var.l0, sparseIntArray);
        }
        f(i + 1, ai2Var.g0, sparseIntArray);
        f(i + 2, ai2Var.B0, sparseIntArray);
        f(i + 3, ai2Var.T0, sparseIntArray);
        f(i + 4, ai2Var.W0, sparseIntArray);
        f(i + 5, ai2Var.Z0, sparseIntArray);
        f(i + 6, ai2Var.N0, sparseIntArray);
        f(i + 7, ai2Var.O0, sparseIntArray);
        f(i + 8, ai2Var.P0, sparseIntArray);
        f(i + 9, ai2Var.Q0, sparseIntArray);
        f(i + 10, ai2Var.S0, sparseIntArray);
        f(i + 11, ai2Var.R0, sparseIntArray);
        f(i + 12, ai2Var.a1, sparseIntArray);
        f(i + 13, ai2Var.f1, sparseIntArray);
        f(i + 14, ai2Var.g1, sparseIntArray);
        f(i + 15, ai2Var.h1, sparseIntArray);
        f(i + 16, ai2Var.i1, sparseIntArray);
        f(i + 17, ai2Var.j1, sparseIntArray);
        f(i + 18, ai2Var.n0, sparseIntArray);
        f(i + 19, ai2Var.o0, sparseIntArray);
        f(i + 20, ai2Var.p0, sparseIntArray);
        f(i + 21, ai2Var.q0, sparseIntArray);
        f(i + 22, ai2Var.r0, sparseIntArray);
    }
}
