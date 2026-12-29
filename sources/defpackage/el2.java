package defpackage;
public final class el2 implements y2a {
    public final y2a a;
    public final boolean b;
    public boolean c;
    public final fl2 d;

    public el2(fl2 fl2Var, y2a y2aVar, boolean z) {
        this.d = fl2Var;
        this.a = y2aVar;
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
    public final boolean d() {
        if (!this.d.a() && this.a.d()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        this.a.e();
    }

    @Override
    public final int o(long j) {
        if (this.d.a()) {
            return -3;
        }
        return this.a.o(j);
    }

    @Override
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        fl2 fl2Var = this.d;
        if (fl2Var.a()) {
            return -3;
        }
        boolean z = fl2Var.x;
        y2a y2aVar = this.a;
        if (z) {
            int p = y2aVar.p(ey3Var, xb3Var, i);
            if (p == -5) {
                fl2.e(ey3Var, fl2Var.r, fl2Var.s);
                return -5;
            }
            return p;
        } else if (this.c) {
            xb3Var.setFlags(4);
            return -4;
        } else {
            long u = fl2Var.u();
            int p2 = y2aVar.p(ey3Var, xb3Var, i);
            if (fl2Var.n != -9223372036854775807L && p2 != -3) {
                fl2Var.n = -9223372036854775807L;
            }
            if (p2 == -5) {
                fl2.e(ey3Var, fl2Var.r, fl2Var.s);
                return -5;
            }
            long j = fl2Var.s;
            if (j != Long.MIN_VALUE && ((p2 == -4 && xb3Var.e >= j) || (p2 == -3 && u == Long.MIN_VALUE && !xb3Var.d))) {
                xb3Var.clear();
                xb3Var.setFlags(4);
                this.c = true;
                return -4;
            }
            return p2;
        }
    }
}
