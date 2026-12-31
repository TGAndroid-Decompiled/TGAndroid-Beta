package defpackage;

import j$.util.Objects;
public final class o20 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final i10 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public o20(n20 n20Var) {
        this.a = n20Var.a;
        this.b = n20Var.b;
        this.c = n20Var.c;
        this.d = n20Var.d;
        this.e = n20Var.e;
        this.f = n20Var.f;
        this.g = n20Var.g;
        this.h = n20Var.h;
        this.i = n20Var.i;
        this.j = n20Var.j;
        this.k = n20Var.k;
    }

    public final n20 a() {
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
            if (obj != null && o20.class == obj.getClass()) {
                o20 o20Var = (o20) obj;
                if (this.a == o20Var.a && this.b == o20Var.b && this.c == o20Var.c && this.d == o20Var.d && this.e == o20Var.e && this.f == o20Var.f && this.h == o20Var.h && this.i == o20Var.i && this.j == o20Var.j && this.k == o20Var.k && this.g.equals(o20Var.g)) {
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
