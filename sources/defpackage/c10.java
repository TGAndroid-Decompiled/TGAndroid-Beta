package defpackage;

import j$.util.Objects;
public final class c10 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final a00 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public c10(b10 b10Var) {
        this.a = b10Var.a;
        this.b = b10Var.b;
        this.c = b10Var.c;
        this.d = b10Var.d;
        this.e = b10Var.e;
        this.f = b10Var.f;
        this.g = b10Var.g;
        this.h = b10Var.h;
        this.i = b10Var.i;
        this.j = b10Var.j;
        this.k = b10Var.k;
    }

    public final b10 a() {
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
            if (obj != null && c10.class == obj.getClass()) {
                c10 c10Var = (c10) obj;
                if (this.a == c10Var.a && this.b == c10Var.b && this.c == c10Var.c && this.d == c10Var.d && this.e == c10Var.e && this.f == c10Var.f && this.h == c10Var.h && this.i == c10Var.i && this.j == c10Var.j && this.k == c10Var.k && this.g.equals(c10Var.g)) {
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
