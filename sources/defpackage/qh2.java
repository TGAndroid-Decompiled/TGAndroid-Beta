package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class qh2 extends mre {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final wh2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public qh2(wh2 wh2Var) {
        this.m = wh2Var;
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
        wh2 wh2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= wh2Var.X0 && i2 < wh2Var.Y0) {
            return ((TLObject) this.k.get(i - i3)).equals(wh2Var.G.get(i2 - wh2Var.X0));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= wh2Var.U0 && i2 < wh2Var.V0) {
            return ((TLObject) this.l.get(i - i4)).equals(wh2Var.H.get(i2 - wh2Var.U0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= wh2Var.E0 && i2 < wh2Var.F0) {
            return ((TLObject) this.j.get(i - i5)).equals(wh2Var.F.get(i2 - wh2Var.E0));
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
        wh2 wh2Var = this.m;
        f(1, wh2Var.v0, sparseIntArray);
        f(2, wh2Var.z0, sparseIntArray);
        f(3, wh2Var.A0, sparseIntArray);
        f(4, wh2Var.C0, sparseIntArray);
        f(5, wh2Var.D0, sparseIntArray);
        f(6, wh2Var.G0, sparseIntArray);
        f(7, wh2Var.H0, sparseIntArray);
        f(8, wh2Var.s0, sparseIntArray);
        f(9, wh2Var.t0, sparseIntArray);
        f(10, wh2Var.u0, sparseIntArray);
        f(11, wh2Var.b1, sparseIntArray);
        f(12, wh2Var.c1, sparseIntArray);
        f(13, wh2Var.S, sparseIntArray);
        f(14, wh2Var.T, sparseIntArray);
        f(15, wh2Var.U, sparseIntArray);
        f(16, wh2Var.e0, sparseIntArray);
        f(17, wh2Var.d0, sparseIntArray);
        f(18, wh2Var.f0, sparseIntArray);
        f(19, wh2Var.h0, sparseIntArray);
        f(20, wh2Var.m0, sparseIntArray);
        f(21, wh2Var.i0, sparseIntArray);
        f(22, wh2Var.j0, sparseIntArray);
        int i = 23;
        f(23, wh2Var.k0, sparseIntArray);
        if (wh2Var.x) {
            i = 24;
            f(24, wh2Var.l0, sparseIntArray);
        }
        f(i + 1, wh2Var.g0, sparseIntArray);
        f(i + 2, wh2Var.B0, sparseIntArray);
        f(i + 3, wh2Var.T0, sparseIntArray);
        f(i + 4, wh2Var.W0, sparseIntArray);
        f(i + 5, wh2Var.Z0, sparseIntArray);
        f(i + 6, wh2Var.N0, sparseIntArray);
        f(i + 7, wh2Var.O0, sparseIntArray);
        f(i + 8, wh2Var.P0, sparseIntArray);
        f(i + 9, wh2Var.Q0, sparseIntArray);
        f(i + 10, wh2Var.S0, sparseIntArray);
        f(i + 11, wh2Var.R0, sparseIntArray);
        f(i + 12, wh2Var.a1, sparseIntArray);
        f(i + 13, wh2Var.f1, sparseIntArray);
        f(i + 14, wh2Var.g1, sparseIntArray);
        f(i + 15, wh2Var.h1, sparseIntArray);
        f(i + 16, wh2Var.i1, sparseIntArray);
        f(i + 17, wh2Var.j1, sparseIntArray);
        f(i + 18, wh2Var.n0, sparseIntArray);
        f(i + 19, wh2Var.o0, sparseIntArray);
        f(i + 20, wh2Var.p0, sparseIntArray);
        f(i + 21, wh2Var.q0, sparseIntArray);
        f(i + 22, wh2Var.r0, sparseIntArray);
    }
}
