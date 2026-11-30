package defpackage;

import java.util.ArrayList;
public final class gy9 extends nle {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final ky9 j;

    public gy9(ky9 ky9Var, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = ky9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = arrayList;
        this.g = i6;
        this.h = i7;
        this.i = arrayList2;
    }

    @Override
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override
    public final boolean b(int i, int i2) {
        y57 y57Var;
        ky9 ky9Var = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != ky9Var.s) {
                if (i == this.c && i2 == ky9Var.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        y57 y57Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            y57Var = (y57) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                y57Var = (y57) this.i.get(i - i4);
            } else {
                y57Var = null;
            }
        }
        int i5 = ky9Var.w;
        if (i2 >= i5 && i2 < ky9Var.x) {
            y57Var2 = (y57) ky9Var.e.get(i2 - i5);
        } else {
            int i6 = ky9Var.E;
            if (i2 >= i6 && i2 < ky9Var.F) {
                y57Var2 = (y57) ky9Var.f.get(i2 - i6);
            }
        }
        if (y57Var2 != null && y57Var != null && y57Var2.F0() != null && y57Var.F0() != null && y57Var2.F0().id == y57Var.F0().id) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.j.r;
    }

    @Override
    public final int d() {
        return this.a;
    }
}
