package defpackage;
public final class sn2 implements uaa {
    public final uaa a;
    public final boolean b;
    public boolean c;
    public final tn2 d;

    public sn2(tn2 tn2Var, uaa uaaVar, boolean z) {
        this.d = tn2Var;
        this.a = uaaVar;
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
    public final void b() {
        this.a.b();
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
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        tn2 tn2Var = this.d;
        if (tn2Var.a()) {
            return -3;
        }
        boolean z = tn2Var.x;
        uaa uaaVar = this.a;
        if (z) {
            int u = uaaVar.u(ti4Var, te3Var, i);
            if (u == -5) {
                tn2.d(ti4Var, tn2Var.r, tn2Var.s);
                return -5;
            }
            return u;
        } else if (this.c) {
            te3Var.setFlags(4);
            return -4;
        } else {
            long t = tn2Var.t();
            int u2 = uaaVar.u(ti4Var, te3Var, i);
            if (tn2Var.n != -9223372036854775807L && u2 != -3) {
                tn2Var.n = -9223372036854775807L;
            }
            if (u2 == -5) {
                tn2.d(ti4Var, tn2Var.r, tn2Var.s);
                return -5;
            }
            long j = tn2Var.s;
            if (j != Long.MIN_VALUE && ((u2 == -4 && te3Var.e >= j) || (u2 == -3 && t == Long.MIN_VALUE && !te3Var.d))) {
                te3Var.clear();
                te3Var.setFlags(4);
                this.c = true;
                return -4;
            }
            return u2;
        }
    }
}
