package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class ph2 extends klh {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final vh2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public ph2(vh2 vh2Var) {
        this.m = vh2Var;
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
        vh2 vh2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= vh2Var.a1 && i2 < vh2Var.b1) {
            return ((TLObject) this.k.get(i - i3)).equals(vh2Var.J.get(i2 - vh2Var.a1));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= vh2Var.X0 && i2 < vh2Var.Y0) {
            return ((TLObject) this.l.get(i - i4)).equals(vh2Var.K.get(i2 - vh2Var.X0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= vh2Var.H0 && i2 < vh2Var.I0) {
            return ((TLObject) this.j.get(i - i5)).equals(vh2Var.I.get(i2 - vh2Var.H0));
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
        vh2 vh2Var = this.m;
        f(1, vh2Var.y0, sparseIntArray);
        f(2, vh2Var.C0, sparseIntArray);
        f(3, vh2Var.D0, sparseIntArray);
        f(4, vh2Var.F0, sparseIntArray);
        f(5, vh2Var.G0, sparseIntArray);
        f(6, vh2Var.J0, sparseIntArray);
        f(7, vh2Var.K0, sparseIntArray);
        f(8, vh2Var.v0, sparseIntArray);
        f(9, vh2Var.w0, sparseIntArray);
        f(10, vh2Var.x0, sparseIntArray);
        f(11, vh2Var.e1, sparseIntArray);
        f(12, vh2Var.f1, sparseIntArray);
        f(13, vh2Var.V, sparseIntArray);
        f(14, vh2Var.W, sparseIntArray);
        f(15, vh2Var.X, sparseIntArray);
        f(16, vh2Var.h0, sparseIntArray);
        f(17, vh2Var.g0, sparseIntArray);
        f(18, vh2Var.i0, sparseIntArray);
        f(19, vh2Var.k0, sparseIntArray);
        f(20, vh2Var.p0, sparseIntArray);
        f(21, vh2Var.l0, sparseIntArray);
        f(22, vh2Var.m0, sparseIntArray);
        int i = 23;
        f(23, vh2Var.n0, sparseIntArray);
        if (vh2Var.x) {
            i = 24;
            f(24, vh2Var.o0, sparseIntArray);
        }
        f(i + 1, vh2Var.j0, sparseIntArray);
        f(i + 2, vh2Var.E0, sparseIntArray);
        f(i + 3, vh2Var.W0, sparseIntArray);
        f(i + 4, vh2Var.Z0, sparseIntArray);
        f(i + 5, vh2Var.c1, sparseIntArray);
        f(i + 6, vh2Var.Q0, sparseIntArray);
        f(i + 7, vh2Var.R0, sparseIntArray);
        f(i + 8, vh2Var.S0, sparseIntArray);
        f(i + 9, vh2Var.T0, sparseIntArray);
        f(i + 10, vh2Var.V0, sparseIntArray);
        f(i + 11, vh2Var.U0, sparseIntArray);
        f(i + 12, vh2Var.d1, sparseIntArray);
        f(i + 13, vh2Var.i1, sparseIntArray);
        f(i + 14, vh2Var.j1, sparseIntArray);
        f(i + 15, vh2Var.k1, sparseIntArray);
        f(i + 16, vh2Var.l1, sparseIntArray);
        f(i + 17, vh2Var.m1, sparseIntArray);
        f(i + 18, vh2Var.q0, sparseIntArray);
        f(i + 19, vh2Var.r0, sparseIntArray);
        f(i + 20, vh2Var.s0, sparseIntArray);
        f(i + 21, vh2Var.t0, sparseIntArray);
        f(i + 22, vh2Var.u0, sparseIntArray);
    }
}
