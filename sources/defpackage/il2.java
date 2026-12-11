package defpackage;
public final class il2 implements o0a {
    public final o0a a;
    public final boolean b;
    public boolean c;
    public final jl2 d;

    public il2(jl2 jl2Var, o0a o0aVar, boolean z) {
        this.d = jl2Var;
        this.a = o0aVar;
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
    public final void f() {
        this.a.f();
    }

    @Override
    public final boolean j() {
        if (!this.d.b() && this.a.j()) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.n(j);
    }

    @Override
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        jl2 jl2Var = this.d;
        if (jl2Var.b()) {
            return -3;
        }
        if (this.c) {
            zb3Var.setFlags(4);
            return -4;
        }
        long t = jl2Var.t();
        int r = this.a.r(bq4Var, zb3Var, i);
        if (jl2Var.h != -9223372036854775807L && r != -3) {
            jl2Var.h = -9223372036854775807L;
        }
        if (r == -5) {
            long j = jl2Var.n;
            long j2 = jl2Var.r;
            sr4 sr4Var = (sr4) bq4Var.c;
            sr4Var.getClass();
            int i2 = sr4Var.S;
            int i3 = sr4Var.R;
            if (i3 != 0 || i2 != 0) {
                if (j != 0) {
                    i3 = 0;
                }
                if (j2 != Long.MIN_VALUE) {
                    i2 = 0;
                }
                rr4 a = sr4Var.a();
                a.Q = i3;
                a.R = i2;
                bq4Var.c = new sr4(a);
            }
            return -5;
        }
        long j3 = jl2Var.r;
        if (j3 != Long.MIN_VALUE && ((r == -4 && zb3Var.e >= j3) || (r == -3 && t == Long.MIN_VALUE && !zb3Var.d))) {
            zb3Var.clear();
            zb3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        return r;
    }
}
