package defpackage;

import java.io.IOException;
public final class rc3 {
    public final s41 a;
    public final wi9 b;
    public final ai0 c;
    public final n83 d;
    public final long e;
    public final long f;

    public rc3(long j, wi9 wi9Var, ai0 ai0Var, s41 s41Var, long j2, n83 n83Var) {
        this.e = j;
        this.b = wi9Var;
        this.c = ai0Var;
        this.f = j2;
        this.a = s41Var;
        this.d = n83Var;
    }

    public final rc3 a(long j, wi9 wi9Var) {
        long D;
        long j2;
        n83 b = this.b.b();
        n83 b2 = wi9Var.b();
        if (b != null && b2 != null && b.N() && b.V(j) != 0 && b2.V(j) != 0) {
            long V = b.V(j);
            long S = b.S();
            long e = b.e(S);
            long j3 = V + S;
            long j4 = j3 - 1;
            long k = b.k(j4, j) + b.e(j4);
            long S2 = b2.S();
            long e2 = b2.e(S2);
            int i = (k > e2 ? 1 : (k == e2 ? 0 : -1));
            long j5 = this.f;
            if (i == 0) {
                j2 = (j3 - S2) + j5;
            } else if (i >= 0) {
                if (e2 < e) {
                    D = j5 - (b2.D(e, j) - S);
                } else {
                    D = (b.D(e2, j) - S2) + j5;
                }
                j2 = D;
            } else {
                throw new IOException();
            }
            return new rc3(j, wi9Var, this.c, this.a, j2, b2);
        }
        return new rc3(j, wi9Var, this.c, this.a, this.f, b2);
    }

    public final long b(long j) {
        n83 n83Var = this.d;
        n83Var.getClass();
        long j2 = this.e;
        n83Var.getClass();
        return (n83Var.W(j2, j) + (n83Var.p(j2, j) + this.f)) - 1;
    }

    public final long c() {
        n83 n83Var = this.d;
        n83Var.getClass();
        return n83Var.V(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        n83 n83Var = this.d;
        n83Var.getClass();
        return n83Var.k(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        n83 n83Var = this.d;
        n83Var.getClass();
        return n83Var.e(j - this.f);
    }

    public final boolean f(long j, long j2) {
        n83 n83Var = this.d;
        n83Var.getClass();
        if (!n83Var.N() && j2 != -9223372036854775807L && d(j) > j2) {
            return false;
        }
        return true;
    }
}
