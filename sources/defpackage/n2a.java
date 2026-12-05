package defpackage;

import java.util.ArrayList;
public final class n2a extends hre {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final r2a j;

    public n2a(r2a r2aVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = r2aVar;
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
        e97 e97Var;
        r2a r2aVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != r2aVar.s) {
                if (i == this.c && i2 == r2aVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        e97 e97Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            e97Var = (e97) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                e97Var = (e97) this.i.get(i - i4);
            } else {
                e97Var = null;
            }
        }
        int i5 = r2aVar.w;
        if (i2 >= i5 && i2 < r2aVar.x) {
            e97Var2 = (e97) r2aVar.e.get(i2 - i5);
        } else {
            int i6 = r2aVar.E;
            if (i2 >= i6 && i2 < r2aVar.F) {
                e97Var2 = (e97) r2aVar.f.get(i2 - i6);
            }
        }
        if (e97Var2 != null && e97Var != null && e97Var2.F0() != null && e97Var.F0() != null && e97Var2.F0().id == e97Var.F0().id) {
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
