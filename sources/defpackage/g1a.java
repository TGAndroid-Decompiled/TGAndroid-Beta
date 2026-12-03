package defpackage;

import java.util.ArrayList;
public final class g1a extends rpe {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final k1a j;

    public g1a(k1a k1aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = k1aVar;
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
        s87 s87Var;
        k1a k1aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != k1aVar.s) {
                if (i == this.c && i2 == k1aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        s87 s87Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            s87Var = (s87) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                s87Var = (s87) this.i.get(i - i4);
            } else {
                s87Var = null;
            }
        }
        int i5 = k1aVar.w;
        if (i2 >= i5 && i2 < k1aVar.x) {
            s87Var2 = (s87) k1aVar.e.get(i2 - i5);
        } else {
            int i6 = k1aVar.E;
            if (i2 >= i6 && i2 < k1aVar.F) {
                s87Var2 = (s87) k1aVar.f.get(i2 - i6);
            }
        }
        if (s87Var2 != null && s87Var != null && s87Var2.F0() != null && s87Var.F0() != null && s87Var2.F0().id == s87Var.F0().id) {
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
