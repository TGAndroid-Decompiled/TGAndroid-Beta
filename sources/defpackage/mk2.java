package defpackage;
public final class mk2 implements tx9 {
    public final tx9 a;
    public final boolean b;
    public boolean c;
    public final nk2 d;

    public mk2(nk2 nk2Var, tx9 tx9Var, boolean z) {
        this.d = nk2Var;
        this.a = tx9Var;
        this.b = z;
    }

    @Override
    public final int a() {
        int a = this.a.a();
        if (this.d.r != Long.MIN_VALUE) {
            a |= 1;
        }
        if (this.b) {
            return (a & (-3)) | 4;
        }
        return a;
    }

    @Override
    public final void g() {
        this.a.g();
    }

    @Override
    public final boolean i() {
        if (!this.d.b() && this.a.i()) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.m(j);
    }

    @Override
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        nk2 nk2Var = this.d;
        if (nk2Var.b()) {
            return -3;
        }
        if (this.c) {
            ya3Var.setFlags(4);
            return -4;
        }
        long s = nk2Var.s();
        int p = this.a.p(jl4Var, ya3Var, i);
        if (nk2Var.h != -9223372036854775807L && p != -3) {
            nk2Var.h = -9223372036854775807L;
        }
        if (p == -5) {
            long j = nk2Var.n;
            long j2 = nk2Var.r;
            kq4 kq4Var = (kq4) jl4Var.c;
            kq4Var.getClass();
            int i2 = kq4Var.S;
            int i3 = kq4Var.R;
            if (i3 != 0 || i2 != 0) {
                if (j != 0) {
                    i3 = 0;
                }
                if (j2 != Long.MIN_VALUE) {
                    i2 = 0;
                }
                jq4 a = kq4Var.a();
                a.Q = i3;
                a.R = i2;
                jl4Var.c = new kq4(a);
            }
            return -5;
        }
        long j3 = nk2Var.r;
        if (j3 != Long.MIN_VALUE && ((p == -4 && ya3Var.e >= j3) || (p == -3 && s == Long.MIN_VALUE && !ya3Var.d))) {
            ya3Var.clear();
            ya3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        return p;
    }
}
