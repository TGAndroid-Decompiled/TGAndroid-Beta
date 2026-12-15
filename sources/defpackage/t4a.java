package defpackage;

import java.util.ArrayList;
public final class t4a extends bue {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final x4a j;

    public t4a(x4a x4aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = x4aVar;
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
        ab7 ab7Var;
        x4a x4aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != x4aVar.s) {
                if (i == this.c && i2 == x4aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        ab7 ab7Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            ab7Var = (ab7) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                ab7Var = (ab7) this.i.get(i - i4);
            } else {
                ab7Var = null;
            }
        }
        int i5 = x4aVar.w;
        if (i2 >= i5 && i2 < x4aVar.x) {
            ab7Var2 = (ab7) x4aVar.e.get(i2 - i5);
        } else {
            int i6 = x4aVar.E;
            if (i2 >= i6 && i2 < x4aVar.F) {
                ab7Var2 = (ab7) x4aVar.f.get(i2 - i6);
            }
        }
        if (ab7Var2 != null && ab7Var != null && ab7Var2.F0() != null && ab7Var.F0() != null && ab7Var2.F0().id == ab7Var.F0().id) {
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
