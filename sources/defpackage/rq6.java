package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
public final class rq6 extends uhh {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final SparseIntArray h = new SparseIntArray();
    public final SparseIntArray i = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final xq6 l;

    public rq6(xq6 xq6Var) {
        this.l = xq6Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        xzb xzbVar;
        xzb xzbVar2;
        int i5 = this.b;
        xq6 xq6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = xq6Var.H) && i2 < xq6Var.I) || (i2 >= xq6Var.L && i2 < xq6Var.M))) {
            if (i2 >= i4 && i2 < xq6Var.I) {
                xzbVar = (xzb) xq6Var.m0.get(i2 - i4);
            } else {
                xzbVar = (xzb) xq6Var.n0.get(i2 - xq6Var.L);
            }
            int i6 = this.b;
            if (i >= i6 && i < this.c) {
                xzbVar2 = (xzb) this.j.get(i - i6);
            } else {
                xzbVar2 = (xzb) this.k.get(i - this.d);
            }
            return xzbVar2.link.equals(xzbVar.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = xq6Var.Y) && i2 < xq6Var.Z) {
            if (i - i7 == i2 - i3) {
                return true;
            }
            return false;
        }
        int i8 = this.h.get(i, -1);
        int i9 = this.i.get(i2, -1);
        if (i8 >= 0 && i8 == i9) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.l.b0;
    }

    @Override
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        xq6 xq6Var = this.l;
        f(1, xq6Var.r, sparseIntArray);
        f(2, xq6Var.s, sparseIntArray);
        f(3, xq6Var.w, sparseIntArray);
        f(4, xq6Var.x, sparseIntArray);
        f(5, xq6Var.y, sparseIntArray);
        f(6, xq6Var.P, sparseIntArray);
        f(7, xq6Var.R, sparseIntArray);
        f(8, xq6Var.S, sparseIntArray);
        f(9, xq6Var.U, sparseIntArray);
        f(10, xq6Var.V, sparseIntArray);
        f(11, xq6Var.W, sparseIntArray);
        f(12, xq6Var.T, sparseIntArray);
        f(13, xq6Var.J, sparseIntArray);
    }
}
