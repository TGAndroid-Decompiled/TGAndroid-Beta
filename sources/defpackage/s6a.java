package defpackage;

import java.util.ArrayList;
public final class s6a extends hxe {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final w6a j;

    public s6a(w6a w6aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = w6aVar;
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
        fc7 fc7Var;
        w6a w6aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != w6aVar.s) {
                if (i == this.c && i2 == w6aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        fc7 fc7Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            fc7Var = (fc7) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                fc7Var = (fc7) this.i.get(i - i4);
            } else {
                fc7Var = null;
            }
        }
        int i5 = w6aVar.w;
        if (i2 >= i5 && i2 < w6aVar.x) {
            fc7Var2 = (fc7) w6aVar.e.get(i2 - i5);
        } else {
            int i6 = w6aVar.E;
            if (i2 >= i6 && i2 < w6aVar.F) {
                fc7Var2 = (fc7) w6aVar.f.get(i2 - i6);
            }
        }
        if (fc7Var2 != null && fc7Var != null && fc7Var2.I0() != null && fc7Var.I0() != null && fc7Var2.I0().id == fc7Var.I0().id) {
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
