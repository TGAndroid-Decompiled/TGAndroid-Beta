package defpackage;

import java.io.IOException;
public final class a93 implements eh6 {
    public final d93 a;

    public a93(d93 d93Var) {
        this.a = d93Var;
    }

    public final void a() {
        long j;
        d93 d93Var = this.a;
        synchronized (zsd.b) {
            if (zsd.c) {
                j = zsd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        d93Var.N = j;
        d93Var.z(true);
    }

    @Override
    public final void i(hh6 hh6Var, long j, long j2, boolean z) {
        this.a.x((y68) hh6Var, j, j2);
    }

    @Override
    public final void l(hh6 hh6Var, long j, long j2) {
        y68 y68Var = (y68) hh6Var;
        d93 d93Var = this.a;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        ch6 ch6Var = new ch6(bh6Var);
        d93Var.n.getClass();
        d93Var.r.p(ch6Var, y68Var.c);
        d93Var.N = ((Long) y68Var.f).longValue() - j;
        d93Var.z(true);
    }

    @Override
    public final fh6 z(hh6 hh6Var, long j, long j2, IOException iOException, int i) {
        y68 y68Var = (y68) hh6Var;
        d93 d93Var = this.a;
        kq kqVar = d93Var.r;
        bh6 bh6Var = new bh6(y68Var.a, y68Var.b, j);
        ybb ybbVar = y68Var.d;
        bh6Var.d = ybbVar.c;
        bh6Var.e = ybbVar.d;
        bh6Var.f = j2;
        bh6Var.g = ybbVar.b;
        kqVar.s(new ch6(bh6Var), y68Var.c, iOException, true);
        d93Var.n.getClass();
        d93Var.y(iOException);
        return w37.y;
    }

    @Override
    public final void r(hh6 hh6Var, long j, long j2, int i) {
    }
}
