package defpackage;

import java.util.ArrayList;
public final class p0a extends soe {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final t0a j;

    public p0a(t0a t0aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = t0aVar;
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
        a87 a87Var;
        t0a t0aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != t0aVar.s) {
                if (i == this.c && i2 == t0aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        a87 a87Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            a87Var = (a87) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                a87Var = (a87) this.i.get(i - i4);
            } else {
                a87Var = null;
            }
        }
        int i5 = t0aVar.w;
        if (i2 >= i5 && i2 < t0aVar.x) {
            a87Var2 = (a87) t0aVar.e.get(i2 - i5);
        } else {
            int i6 = t0aVar.E;
            if (i2 >= i6 && i2 < t0aVar.F) {
                a87Var2 = (a87) t0aVar.f.get(i2 - i6);
            }
        }
        if (a87Var2 != null && a87Var != null && a87Var2.F0() != null && a87Var.F0() != null && a87Var2.F0().id == a87Var.F0().id) {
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
