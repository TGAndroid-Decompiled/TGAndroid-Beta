package defpackage;

import java.util.ArrayList;
public final class h1a extends rpe {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final l1a j;

    public h1a(l1a l1aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = l1aVar;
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
        u87 u87Var;
        l1a l1aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != l1aVar.s) {
                if (i == this.c && i2 == l1aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        u87 u87Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            u87Var = (u87) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                u87Var = (u87) this.i.get(i - i4);
            } else {
                u87Var = null;
            }
        }
        int i5 = l1aVar.w;
        if (i2 >= i5 && i2 < l1aVar.x) {
            u87Var2 = (u87) l1aVar.e.get(i2 - i5);
        } else {
            int i6 = l1aVar.E;
            if (i2 >= i6 && i2 < l1aVar.F) {
                u87Var2 = (u87) l1aVar.f.get(i2 - i6);
            }
        }
        if (u87Var2 != null && u87Var != null && u87Var2.F0() != null && u87Var.F0() != null && u87Var2.F0().id == u87Var.F0().id) {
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
