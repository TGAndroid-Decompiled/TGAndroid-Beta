package defpackage;
public final class rk2 implements tv9 {
    public final tv9 a;
    public final boolean b;
    public boolean c;
    public final sk2 d;

    public rk2(sk2 sk2Var, tv9 tv9Var, boolean z) {
        this.d = sk2Var;
        this.a = tv9Var;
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
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        sk2 sk2Var = this.d;
        if (sk2Var.b()) {
            return -3;
        }
        if (this.c) {
            ab3Var.setFlags(4);
            return -4;
        }
        long t = sk2Var.t();
        int p = this.a.p(pk4Var, ab3Var, i);
        if (sk2Var.h != -9223372036854775807L && p != -3) {
            sk2Var.h = -9223372036854775807L;
        }
        if (p == -5) {
            long j = sk2Var.n;
            long j2 = sk2Var.r;
            np4 np4Var = (np4) pk4Var.c;
            np4Var.getClass();
            int i2 = np4Var.S;
            int i3 = np4Var.R;
            if (i3 != 0 || i2 != 0) {
                if (j != 0) {
                    i3 = 0;
                }
                if (j2 != Long.MIN_VALUE) {
                    i2 = 0;
                }
                mp4 a = np4Var.a();
                a.Q = i3;
                a.R = i2;
                pk4Var.c = new np4(a);
            }
            return -5;
        }
        long j3 = sk2Var.r;
        if (j3 != Long.MIN_VALUE && ((p == -4 && ab3Var.e >= j3) || (p == -3 && t == Long.MIN_VALUE && !ab3Var.d))) {
            ab3Var.clear();
            ab3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        return p;
    }
}
