package defpackage;

import j$.util.Objects;
public final class k30 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final e20 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public k30(j30 j30Var) {
        this.a = j30Var.a;
        this.b = j30Var.b;
        this.c = j30Var.c;
        this.d = j30Var.d;
        this.e = j30Var.e;
        this.f = j30Var.f;
        this.g = j30Var.g;
        this.h = j30Var.h;
        this.i = j30Var.i;
        this.j = j30Var.j;
        this.k = j30Var.k;
    }

    public final j30 a() {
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
            if (obj != null && k30.class == obj.getClass()) {
                k30 k30Var = (k30) obj;
                if (this.a == k30Var.a && this.b == k30Var.b && this.c == k30Var.c && this.d == k30Var.d && this.e == k30Var.e && this.f == k30Var.f && this.h == k30Var.h && this.i == k30Var.i && this.j == k30Var.j && this.k == k30Var.k && this.g.equals(k30Var.g)) {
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
