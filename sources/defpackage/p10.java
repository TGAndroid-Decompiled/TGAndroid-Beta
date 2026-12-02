package defpackage;

import j$.util.Objects;
public final class p10 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final n00 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public p10(o10 o10Var) {
        this.a = o10Var.a;
        this.b = o10Var.b;
        this.c = o10Var.c;
        this.d = o10Var.d;
        this.e = o10Var.e;
        this.f = o10Var.f;
        this.g = o10Var.g;
        this.h = o10Var.h;
        this.i = o10Var.i;
        this.j = o10Var.j;
        this.k = o10Var.k;
    }

    public final o10 a() {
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
            if (obj != null && p10.class == obj.getClass()) {
                p10 p10Var = (p10) obj;
                if (this.a == p10Var.a && this.b == p10Var.b && this.c == p10Var.c && this.d == p10Var.d && this.e == p10Var.e && this.f == p10Var.f && this.h == p10Var.h && this.i == p10Var.i && this.j == p10Var.j && this.k == p10Var.k && this.g.equals(p10Var.g)) {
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
