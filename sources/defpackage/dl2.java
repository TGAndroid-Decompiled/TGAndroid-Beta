package defpackage;
public final class dl2 implements f1a {
    public final f1a a;
    public final boolean b;
    public boolean c;
    public final el2 d;

    public dl2(el2 el2Var, f1a f1aVar, boolean z) {
        this.d = el2Var;
        this.a = f1aVar;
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
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        el2 el2Var = this.d;
        if (el2Var.a()) {
            return -3;
        }
        boolean z = el2Var.x;
        f1a f1aVar = this.a;
        if (z) {
            int p = f1aVar.p(dy3Var, wb3Var, i);
            if (p == -5) {
                el2.e(dy3Var, el2Var.r, el2Var.s);
                return -5;
            }
            return p;
        } else if (this.c) {
            wb3Var.setFlags(4);
            return -4;
        } else {
            long u = el2Var.u();
            int p2 = f1aVar.p(dy3Var, wb3Var, i);
            if (el2Var.n != -9223372036854775807L && p2 != -3) {
                el2Var.n = -9223372036854775807L;
            }
            if (p2 == -5) {
                el2.e(dy3Var, el2Var.r, el2Var.s);
                return -5;
            }
            long j = el2Var.s;
            if (j != Long.MIN_VALUE && ((p2 == -4 && wb3Var.e >= j) || (p2 == -3 && u == Long.MIN_VALUE && !wb3Var.d))) {
                wb3Var.clear();
                wb3Var.setFlags(4);
                this.c = true;
                return -4;
            }
            return p2;
        }
    }
}
