package defpackage;

import java.util.ArrayList;
public final class cda extends f6f {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final gda j;

    public cda(gda gdaVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = gdaVar;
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
        qh7 qh7Var;
        gda gdaVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != gdaVar.s) {
                if (i == this.c && i2 == gdaVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        qh7 qh7Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            qh7Var = (qh7) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                qh7Var = (qh7) this.i.get(i - i4);
            } else {
                qh7Var = null;
            }
        }
        int i5 = gdaVar.w;
        if (i2 >= i5 && i2 < gdaVar.x) {
            qh7Var2 = (qh7) gdaVar.e.get(i2 - i5);
        } else {
            int i6 = gdaVar.H;
            if (i2 >= i6 && i2 < gdaVar.I) {
                qh7Var2 = (qh7) gdaVar.f.get(i2 - i6);
            }
        }
        if (qh7Var2 != null && qh7Var != null && qh7Var2.I0() != null && qh7Var.I0() != null && qh7Var2.I0().id == qh7Var.I0().id) {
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
