package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class eg2 extends nle {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final kg2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public eg2(kg2 kg2Var) {
        this.m = kg2Var;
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
        kg2 kg2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= kg2Var.X0 && i2 < kg2Var.Y0) {
            return ((TLObject) this.k.get(i - i3)).equals(kg2Var.G.get(i2 - kg2Var.X0));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= kg2Var.U0 && i2 < kg2Var.V0) {
            return ((TLObject) this.l.get(i - i4)).equals(kg2Var.H.get(i2 - kg2Var.U0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= kg2Var.E0 && i2 < kg2Var.F0) {
            return ((TLObject) this.j.get(i - i5)).equals(kg2Var.F.get(i2 - kg2Var.E0));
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
        kg2 kg2Var = this.m;
        f(1, kg2Var.v0, sparseIntArray);
        f(2, kg2Var.z0, sparseIntArray);
        f(3, kg2Var.A0, sparseIntArray);
        f(4, kg2Var.C0, sparseIntArray);
        f(5, kg2Var.D0, sparseIntArray);
        f(6, kg2Var.G0, sparseIntArray);
        f(7, kg2Var.H0, sparseIntArray);
        f(8, kg2Var.s0, sparseIntArray);
        f(9, kg2Var.t0, sparseIntArray);
        f(10, kg2Var.u0, sparseIntArray);
        f(11, kg2Var.b1, sparseIntArray);
        f(12, kg2Var.c1, sparseIntArray);
        f(13, kg2Var.S, sparseIntArray);
        f(14, kg2Var.T, sparseIntArray);
        f(15, kg2Var.U, sparseIntArray);
        f(16, kg2Var.e0, sparseIntArray);
        f(17, kg2Var.d0, sparseIntArray);
        f(18, kg2Var.f0, sparseIntArray);
        f(19, kg2Var.h0, sparseIntArray);
        f(20, kg2Var.m0, sparseIntArray);
        f(21, kg2Var.i0, sparseIntArray);
        f(22, kg2Var.j0, sparseIntArray);
        int i = 23;
        f(23, kg2Var.k0, sparseIntArray);
        if (kg2Var.x) {
            i = 24;
            f(24, kg2Var.l0, sparseIntArray);
        }
        f(i + 1, kg2Var.g0, sparseIntArray);
        f(i + 2, kg2Var.B0, sparseIntArray);
        f(i + 3, kg2Var.T0, sparseIntArray);
        f(i + 4, kg2Var.W0, sparseIntArray);
        f(i + 5, kg2Var.Z0, sparseIntArray);
        f(i + 6, kg2Var.N0, sparseIntArray);
        f(i + 7, kg2Var.O0, sparseIntArray);
        f(i + 8, kg2Var.P0, sparseIntArray);
        f(i + 9, kg2Var.Q0, sparseIntArray);
        f(i + 10, kg2Var.S0, sparseIntArray);
        f(i + 11, kg2Var.R0, sparseIntArray);
        f(i + 12, kg2Var.a1, sparseIntArray);
        f(i + 13, kg2Var.f1, sparseIntArray);
        f(i + 14, kg2Var.g1, sparseIntArray);
        f(i + 15, kg2Var.h1, sparseIntArray);
        f(i + 16, kg2Var.i1, sparseIntArray);
        f(i + 17, kg2Var.j1, sparseIntArray);
        f(i + 18, kg2Var.n0, sparseIntArray);
        f(i + 19, kg2Var.o0, sparseIntArray);
        f(i + 20, kg2Var.p0, sparseIntArray);
        f(i + 21, kg2Var.q0, sparseIntArray);
        f(i + 22, kg2Var.r0, sparseIntArray);
    }
}
