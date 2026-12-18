package defpackage;

import j$.util.Objects;
public final class j20 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final e10 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public j20(i20 i20Var) {
        this.a = i20Var.a;
        this.b = i20Var.b;
        this.c = i20Var.c;
        this.d = i20Var.d;
        this.e = i20Var.e;
        this.f = i20Var.f;
        this.g = i20Var.g;
        this.h = i20Var.h;
        this.i = i20Var.i;
        this.j = i20Var.j;
        this.k = i20Var.k;
    }

    public final i20 a() {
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
            if (obj != null && j20.class == obj.getClass()) {
                j20 j20Var = (j20) obj;
                if (this.a == j20Var.a && this.b == j20Var.b && this.c == j20Var.c && this.d == j20Var.d && this.e == j20Var.e && this.f == j20Var.f && this.h == j20Var.h && this.i == j20Var.i && this.j == j20Var.j && this.k == j20Var.k && this.g.equals(j20Var.g)) {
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
