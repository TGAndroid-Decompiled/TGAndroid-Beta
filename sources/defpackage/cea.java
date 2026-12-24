package defpackage;

import java.util.ArrayList;
public final class cea extends k7f {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public final ArrayList i;
    public final gea j;

    public cea(gea geaVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = geaVar;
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
        fi7 fi7Var;
        gea geaVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i != this.b || i2 != geaVar.s) {
                if (i == this.c && i2 == geaVar.y) {
                    return true;
                }
            } else {
                return true;
            }
        }
        fi7 fi7Var2 = null;
        int i3 = this.d;
        if (i >= i3 && i < this.e) {
            fi7Var = (fi7) this.f.get(i - i3);
        } else {
            int i4 = this.g;
            if (i >= i4 && i < this.h) {
                fi7Var = (fi7) this.i.get(i - i4);
            } else {
                fi7Var = null;
            }
        }
        int i5 = geaVar.w;
        if (i2 >= i5 && i2 < geaVar.x) {
            fi7Var2 = (fi7) geaVar.e.get(i2 - i5);
        } else {
            int i6 = geaVar.H;
            if (i2 >= i6 && i2 < geaVar.I) {
                fi7Var2 = (fi7) geaVar.f.get(i2 - i6);
            }
        }
        if (fi7Var2 != null && fi7Var != null && fi7Var2.I0() != null && fi7Var.I0() != null && fi7Var2.I0().id == fi7Var.I0().id) {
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
