package defpackage;

import java.util.ArrayList;
public final class a4a extends uhh {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final e4a j;

    public a4a(e4a e4aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = e4aVar;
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
        xa7 xa7Var;
        e4a e4aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != e4aVar.s) {
                if (i == this.c && i2 == e4aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        xa7 xa7Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            xa7Var = (xa7) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                xa7Var = (xa7) this.i.get(i - i4);
            } else {
                xa7Var = null;
            }
        }
        int i5 = e4aVar.w;
        if (i2 >= i5 && i2 < e4aVar.x) {
            xa7Var2 = (xa7) e4aVar.e.get(i2 - i5);
        } else {
            int i6 = e4aVar.H;
            if (i2 >= i6 && i2 < e4aVar.I) {
                xa7Var2 = (xa7) e4aVar.f.get(i2 - i6);
            }
        }
        if (xa7Var2 != null && xa7Var != null && xa7Var2.I0() != null && xa7Var.I0() != null && xa7Var2.I0().id == xa7Var.I0().id) {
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
