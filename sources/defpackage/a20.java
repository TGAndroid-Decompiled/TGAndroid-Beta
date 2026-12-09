package defpackage;

import j$.util.Objects;
public final class a20 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final y00 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public a20(z10 z10Var) {
        this.a = z10Var.a;
        this.b = z10Var.b;
        this.c = z10Var.c;
        this.d = z10Var.d;
        this.e = z10Var.e;
        this.f = z10Var.f;
        this.g = z10Var.g;
        this.h = z10Var.h;
        this.i = z10Var.i;
        this.j = z10Var.j;
        this.k = z10Var.k;
    }

    public final z10 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.d = this.d;
        obj.e = this.e;
        obj.f = this.f;
        obj.g = this.g;
        obj.h = this.h;
        obj.i = this.i;
        obj.j = this.j;
        obj.k = this.k;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a20.class == obj.getClass()) {
                a20 a20Var = (a20) obj;
                if (this.a == a20Var.a && this.b == a20Var.b && this.c == a20Var.c && this.d == a20Var.d && this.e == a20Var.e && this.f == a20Var.f && this.h == a20Var.h && this.i == a20Var.i && this.j == a20Var.j && this.k == a20Var.k && this.g.equals(a20Var.g)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
