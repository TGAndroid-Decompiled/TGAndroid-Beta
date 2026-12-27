package defpackage;

import java.util.ArrayList;
public final class uda extends uqg {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final yda j;

    public uda(yda ydaVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = ydaVar;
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
        vh7 vh7Var;
        yda ydaVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != ydaVar.s) {
                if (i == this.c && i2 == ydaVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        vh7 vh7Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            vh7Var = (vh7) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                vh7Var = (vh7) this.i.get(i - i4);
            } else {
                vh7Var = null;
            }
        }
        int i5 = ydaVar.w;
        if (i2 >= i5 && i2 < ydaVar.x) {
            vh7Var2 = (vh7) ydaVar.e.get(i2 - i5);
        } else {
            int i6 = ydaVar.H;
            if (i2 >= i6 && i2 < ydaVar.I) {
                vh7Var2 = (vh7) ydaVar.f.get(i2 - i6);
            }
        }
        if (vh7Var2 != null && vh7Var != null && vh7Var2.I0() != null && vh7Var.I0() != null && vh7Var2.I0().id == vh7Var.I0().id) {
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
