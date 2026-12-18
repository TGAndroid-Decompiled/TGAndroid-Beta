package defpackage;

import java.util.ArrayList;
public final class nca extends x4f {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final rca j;

    public nca(rca rcaVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = rcaVar;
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
        ug7 ug7Var;
        rca rcaVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != rcaVar.s) {
                if (i == this.c && i2 == rcaVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        ug7 ug7Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            ug7Var = (ug7) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                ug7Var = (ug7) this.i.get(i - i4);
            } else {
                ug7Var = null;
            }
        }
        int i5 = rcaVar.w;
        if (i2 >= i5 && i2 < rcaVar.x) {
            ug7Var2 = (ug7) rcaVar.e.get(i2 - i5);
        } else {
            int i6 = rcaVar.H;
            if (i2 >= i6 && i2 < rcaVar.I) {
                ug7Var2 = (ug7) rcaVar.f.get(i2 - i6);
            }
        }
        if (ug7Var2 != null && ug7Var != null && ug7Var2.F0() != null && ug7Var.F0() != null && ug7Var2.F0().id == ug7Var.F0().id) {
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
