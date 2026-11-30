package defpackage;
public final class sj2 implements jv9 {
    public final jv9 a;
    public final boolean b;
    public boolean c;
    public final tj2 d;

    public sj2(tj2 tj2Var, jv9 jv9Var, boolean z) {
        this.d = tj2Var;
        this.a = jv9Var;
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
    public final int i(vn4 vn4Var, ba3 ba3Var, int i) {
        tj2 tj2Var = this.d;
        if (tj2Var.b()) {
            return -3;
        }
        if (this.c) {
            ba3Var.setFlags(4);
            return -4;
        }
        long t = tj2Var.t();
        int i2 = this.a.i(vn4Var, ba3Var, i);
        if (tj2Var.h != -9223372036854775807L && i2 != -3) {
            tj2Var.h = -9223372036854775807L;
        }
        if (i2 == -5) {
            long j = tj2Var.n;
            long j2 = tj2Var.r;
            ip4 ip4Var = (ip4) vn4Var.c;
            ip4Var.getClass();
            int i3 = ip4Var.S;
            int i4 = ip4Var.R;
            if (i4 != 0 || i3 != 0) {
                if (j != 0) {
                    i4 = 0;
                }
                if (j2 != Long.MIN_VALUE) {
                    i3 = 0;
                }
                hp4 a = ip4Var.a();
                a.Q = i4;
                a.R = i3;
                vn4Var.c = new ip4(a);
            }
            return -5;
        }
        long j3 = tj2Var.r;
        if (j3 != Long.MIN_VALUE && ((i2 == -4 && ba3Var.e >= j3) || (i2 == -3 && t == Long.MIN_VALUE && !ba3Var.d))) {
            ba3Var.clear();
            ba3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        return i2;
    }

    @Override
    public final boolean k() {
        if (!this.d.b() && this.a.k()) {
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
}
