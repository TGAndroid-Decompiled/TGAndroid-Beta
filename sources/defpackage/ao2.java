package defpackage;
public final class ao2 implements cba {
    public final cba a;
    public final boolean b;
    public boolean c;
    public final bo2 d;

    public ao2(bo2 bo2Var, cba cbaVar, boolean z) {
        this.d = bo2Var;
        this.a = cbaVar;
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
    public final void g() {
        this.a.g();
    }

    @Override
    public final boolean j() {
        if (!this.d.a() && this.a.j()) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        if (this.d.a()) {
            return -3;
        }
        return this.a.o(j);
    }

    @Override
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        bo2 bo2Var = this.d;
        if (bo2Var.a()) {
            return -3;
        }
        boolean z = bo2Var.x;
        cba cbaVar = this.a;
        if (z) {
            int r = cbaVar.r(aj4Var, bf3Var, i);
            if (r == -5) {
                bo2.g(aj4Var, bo2Var.r, bo2Var.s);
                return -5;
            }
            return r;
        } else if (this.c) {
            bf3Var.setFlags(4);
            return -4;
        } else {
            long v = bo2Var.v();
            int r2 = cbaVar.r(aj4Var, bf3Var, i);
            if (bo2Var.n != -9223372036854775807L && r2 != -3) {
                bo2Var.n = -9223372036854775807L;
            }
            if (r2 == -5) {
                bo2.g(aj4Var, bo2Var.r, bo2Var.s);
                return -5;
            }
            long j = bo2Var.s;
            if (j != Long.MIN_VALUE && ((r2 == -4 && bf3Var.e >= j) || (r2 == -3 && v == Long.MIN_VALUE && !bf3Var.d))) {
                bf3Var.clear();
                bf3Var.setFlags(4);
                this.c = true;
                return -4;
            }
            return r2;
        }
    }
}
