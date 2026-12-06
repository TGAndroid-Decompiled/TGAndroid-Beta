package defpackage;
public final class el2 implements c0a {
    public final c0a a;
    public final boolean b;
    public boolean c;
    public final fl2 d;

    public el2(fl2 fl2Var, c0a c0aVar, boolean z) {
        this.d = fl2Var;
        this.a = c0aVar;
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
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        fl2 fl2Var = this.d;
        if (fl2Var.b()) {
            return -3;
        }
        if (this.c) {
            wb3Var.setFlags(4);
            return -4;
        }
        long s = fl2Var.s();
        int q = this.a.q(xp4Var, wb3Var, i);
        if (fl2Var.h != -9223372036854775807L && q != -3) {
            fl2Var.h = -9223372036854775807L;
        }
        if (q == -5) {
            long j = fl2Var.n;
            long j2 = fl2Var.r;
            or4 or4Var = (or4) xp4Var.c;
            or4Var.getClass();
            int i2 = or4Var.S;
            int i3 = or4Var.R;
            if (i3 != 0 || i2 != 0) {
                if (j != 0) {
                    i3 = 0;
                }
                if (j2 != Long.MIN_VALUE) {
                    i2 = 0;
                }
                nr4 a = or4Var.a();
                a.Q = i3;
                a.R = i2;
                xp4Var.c = new or4(a);
            }
            return -5;
        }
        long j3 = fl2Var.r;
        if (j3 != Long.MIN_VALUE && ((q == -4 && wb3Var.e >= j3) || (q == -3 && s == Long.MIN_VALUE && !wb3Var.d))) {
            wb3Var.clear();
            wb3Var.setFlags(4);
            this.c = true;
            return -4;
        }
        return q;
    }
}
