package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
public final class mr6 extends klh {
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
    public final sr6 l;

    public mr6(sr6 sr6Var) {
        this.l = sr6Var;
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
        o2c o2cVar;
        o2c o2cVar2;
        int i5 = this.b;
        sr6 sr6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = sr6Var.H) && i2 < sr6Var.I) || (i2 >= sr6Var.L && i2 < sr6Var.M))) {
            if (i2 >= i4 && i2 < sr6Var.I) {
                o2cVar = (o2c) sr6Var.m0.get(i2 - i4);
            } else {
                o2cVar = (o2c) sr6Var.n0.get(i2 - sr6Var.L);
            }
            int i6 = this.b;
            if (i >= i6 && i < this.c) {
                o2cVar2 = (o2c) this.j.get(i - i6);
            } else {
                o2cVar2 = (o2c) this.k.get(i - this.d);
            }
            return o2cVar2.link.equals(o2cVar.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = sr6Var.Y) && i2 < sr6Var.Z) {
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
        sr6 sr6Var = this.l;
        f(1, sr6Var.r, sparseIntArray);
        f(2, sr6Var.s, sparseIntArray);
        f(3, sr6Var.w, sparseIntArray);
        f(4, sr6Var.x, sparseIntArray);
        f(5, sr6Var.y, sparseIntArray);
        f(6, sr6Var.P, sparseIntArray);
        f(7, sr6Var.R, sparseIntArray);
        f(8, sr6Var.S, sparseIntArray);
        f(9, sr6Var.U, sparseIntArray);
        f(10, sr6Var.V, sparseIntArray);
        f(11, sr6Var.W, sparseIntArray);
        f(12, sr6Var.T, sparseIntArray);
        f(13, sr6Var.J, sparseIntArray);
    }
}
