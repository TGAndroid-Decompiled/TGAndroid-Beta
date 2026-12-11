package defpackage;

import java.util.ArrayList;
public final class l3a extends xre {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final p3a j;

    public l3a(p3a p3aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = p3aVar;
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
        ca7 ca7Var;
        p3a p3aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != p3aVar.s) {
                if (i == this.c && i2 == p3aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        ca7 ca7Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            ca7Var = (ca7) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                ca7Var = (ca7) this.i.get(i - i4);
            } else {
                ca7Var = null;
            }
        }
        int i5 = p3aVar.w;
        if (i2 >= i5 && i2 < p3aVar.x) {
            ca7Var2 = (ca7) p3aVar.e.get(i2 - i5);
        } else {
            int i6 = p3aVar.E;
            if (i2 >= i6 && i2 < p3aVar.F) {
                ca7Var2 = (ca7) p3aVar.f.get(i2 - i6);
            }
        }
        if (ca7Var2 != null && ca7Var != null && ca7Var2.F0() != null && ca7Var.F0() != null && ca7Var2.F0().id == ca7Var.F0().id) {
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
