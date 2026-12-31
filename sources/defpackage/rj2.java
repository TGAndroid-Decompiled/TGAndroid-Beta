package defpackage;
public final class rj2 implements ax9 {
    public final ax9 a;
    public final boolean b;
    public boolean c;
    public final sj2 d;

    public rj2(sj2 sj2Var, ax9 ax9Var, boolean z) {
        this.d = sj2Var;
        this.a = ax9Var;
        this.b = z;
    }

    @Override
    public final int a() {
        int a = this.a.a();
        if (this.d.s != Long.MIN_VALUE) {
            a |= 1;
        }
        if (this.b) {
            return (a & (-3)) | 4;
        }
        return a;
    }

    @Override
    public final void c() {
        this.a.c();
    }

    @Override
    public final boolean j() {
        if (!this.d.a() && this.a.j()) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        if (this.d.a()) {
            return -3;
        }
        return this.a.n(j);
    }

    @Override
    public final int p(oj3 oj3Var, ia3 ia3Var, int i) {
        sj2 sj2Var = this.d;
        if (sj2Var.a()) {
            return -3;
        }
        boolean z = sj2Var.x;
        ax9 ax9Var = this.a;
        if (z) {
            int p = ax9Var.p(oj3Var, ia3Var, i);
            if (p == -5) {
                sj2.e(oj3Var, sj2Var.r, sj2Var.s);
                return -5;
            }
            return p;
        } else if (this.c) {
            ia3Var.setFlags(4);
            return -4;
        } else {
            long v = sj2Var.v();
            int p2 = ax9Var.p(oj3Var, ia3Var, i);
            if (sj2Var.n != -9223372036854775807L && p2 != -3) {
                sj2Var.n = -9223372036854775807L;
            }
            if (p2 == -5) {
                sj2.e(oj3Var, sj2Var.r, sj2Var.s);
                return -5;
            }
            long j = sj2Var.s;
            if (j != Long.MIN_VALUE && ((p2 == -4 && ia3Var.e >= j) || (p2 == -3 && v == Long.MIN_VALUE && !ia3Var.d))) {
                ia3Var.clear();
                ia3Var.setFlags(4);
                this.c = true;
                return -4;
            }
            return p2;
        }
    }
}
