package defpackage;
public final class ul2 implements x1a {
    public final x1a a;
    public final boolean b;
    public boolean c;
    public final vl2 d;

    public ul2(vl2 vl2Var, x1a x1aVar, boolean z) {
        this.d = vl2Var;
        this.a = x1aVar;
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
    public final void b() {
        this.a.b();
    }

    @Override
    public final boolean j() {
        if (!this.d.b() && this.a.j()) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        if (this.d.b()) {
            return -3;
        }
        return this.a.o(j);
    }

    @Override
    public final int t(qq4 qq4Var, nc3 nc3Var, int i) {
        vl2 vl2Var = this.d;
        if (vl2Var.b()) {
            return -3;
        }
        if (this.c) {
            nc3Var.setFlags(4);
            return -4;
        }
        long v = vl2Var.v();
        int t = this.a.t(qq4Var, nc3Var, i);
        if (vl2Var.h != -9223372036854775807L && t != -3) {
            vl2Var.h = -9223372036854775807L;
        }
        if (t == -5) {
            long j = vl2Var.n;
            long j2 = vl2Var.r;
            hs4 hs4Var = (hs4) qq4Var.c;
            hs4Var.getClass();
            int i2 = hs4Var.S;
            int i3 = hs4Var.R;
            if (i3 != 0 || i2 != 0) {
                if (j != 0) {
                    i3 = 0;
                }
                if (j2 != Long.MIN_VALUE) {
                    i2 = 0;
                }
                gs4 a = hs4Var.a();
                a.Q = i3;
                a.R = i2;
                qq4Var.c = new hs4(a);
            }
            return -5;
        }
        long j3 = vl2Var.r;
        if (j3 != Long.MIN_VALUE && ((t == -4 && nc3Var.e >= j3) || (t == -3 && v == Long.MIN_VALUE && !nc3Var.d))) {
            nc3Var.clear();
            nc3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        return t;
    }
}
