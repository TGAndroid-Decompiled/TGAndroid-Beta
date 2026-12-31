package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
public final class un6 extends zth {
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
    public final zn6 l;

    public un6(zn6 zn6Var) {
        this.l = zn6Var;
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
        kxb kxbVar;
        kxb kxbVar2;
        int i5 = this.b;
        zn6 zn6Var = this.l;
        if (((i >= i5 && i < this.c) || (i >= this.d && i < this.e)) && ((i2 >= (i4 = zn6Var.H) && i2 < zn6Var.I) || (i2 >= zn6Var.L && i2 < zn6Var.M))) {
            if (i2 >= i4 && i2 < zn6Var.I) {
                kxbVar = (kxb) zn6Var.m0.get(i2 - i4);
            } else {
                kxbVar = (kxb) zn6Var.n0.get(i2 - zn6Var.L);
            }
            int i6 = this.b;
            if (i >= i6 && i < this.c) {
                kxbVar2 = (kxb) this.j.get(i - i6);
            } else {
                kxbVar2 = (kxb) this.k.get(i - this.d);
            }
            return kxbVar2.link.equals(kxbVar.link);
        }
        int i7 = this.f;
        if (i >= i7 && i < this.g && i2 >= (i3 = zn6Var.Y) && i2 < zn6Var.Z) {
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
        zn6 zn6Var = this.l;
        f(1, zn6Var.r, sparseIntArray);
        f(2, zn6Var.s, sparseIntArray);
        f(3, zn6Var.w, sparseIntArray);
        f(4, zn6Var.x, sparseIntArray);
        f(5, zn6Var.y, sparseIntArray);
        f(6, zn6Var.P, sparseIntArray);
        f(7, zn6Var.R, sparseIntArray);
        f(8, zn6Var.S, sparseIntArray);
        f(9, zn6Var.U, sparseIntArray);
        f(10, zn6Var.V, sparseIntArray);
        f(11, zn6Var.W, sparseIntArray);
        f(12, zn6Var.T, sparseIntArray);
        f(13, zn6Var.J, sparseIntArray);
    }
}
