package defpackage;
public final class sz6 {
    public final n57 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public sz6(n57 n57Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        boolean z6;
        boolean z7 = true;
        if (z4 && !z2) {
            z5 = false;
        } else {
            z5 = true;
        }
        p5f.f(z5);
        if (z3 && !z2) {
            z6 = false;
        } else {
            z6 = true;
        }
        p5f.f(z6);
        if (z && (z2 || z3 || z4)) {
            z7 = false;
        }
        p5f.f(z7);
        this.a = n57Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final sz6 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new sz6(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final sz6 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new sz6(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sz6.class == obj.getClass()) {
                sz6 sz6Var = (sz6) obj;
                if (this.b == sz6Var.b && this.d == sz6Var.d && this.e == sz6Var.e && this.f == sz6Var.f && this.g == sz6Var.g && this.h == sz6Var.h && this.i == sz6Var.i && this.a.equals(sz6Var.a)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
