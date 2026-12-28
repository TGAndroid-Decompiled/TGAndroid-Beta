package defpackage;

import j$.util.Objects;
public final class t20 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final n10 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public t20(s20 s20Var) {
        this.a = s20Var.a;
        this.b = s20Var.b;
        this.c = s20Var.c;
        this.d = s20Var.d;
        this.e = s20Var.e;
        this.f = s20Var.f;
        this.g = s20Var.g;
        this.h = s20Var.h;
        this.i = s20Var.i;
        this.j = s20Var.j;
        this.k = s20Var.k;
    }

    public final s20 a() {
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
            if (obj != null && t20.class == obj.getClass()) {
                t20 t20Var = (t20) obj;
                if (this.a == t20Var.a && this.b == t20Var.b && this.c == t20Var.c && this.d == t20Var.d && this.e == t20Var.e && this.f == t20Var.f && this.h == t20Var.h && this.i == t20Var.i && this.j == t20Var.j && this.k == t20Var.k && this.g.equals(t20Var.g)) {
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
