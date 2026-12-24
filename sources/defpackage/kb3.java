package defpackage;

import java.io.IOException;
public final class kb3 implements tn6 {
    public final nb3 a;

    public kb3(nb3 nb3Var) {
        this.a = nb3Var;
    }

    @Override
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        df8 df8Var = (df8) wn6Var;
        nb3 nb3Var = this.a;
        lr lrVar = nb3Var.r;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        lrVar.t(new rn6(qn6Var), df8Var.c, iOException, true);
        nb3Var.n.getClass();
        nb3Var.y(iOException);
        return bb7.y;
    }

    public final void a() {
        long j;
        nb3 nb3Var = this.a;
        synchronized (x5e.b) {
            if (x5e.c) {
                j = x5e.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        nb3Var.N = j;
        nb3Var.z(true);
    }

    @Override
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        this.a.x((df8) wn6Var, j, j2);
    }

    @Override
    public final void u(wn6 wn6Var, long j, long j2) {
        df8 df8Var = (df8) wn6Var;
        nb3 nb3Var = this.a;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        nb3Var.n.getClass();
        nb3Var.r.q(rn6Var, df8Var.c);
        nb3Var.N = ((Long) df8Var.f).longValue() - j;
        nb3Var.z(true);
    }

    @Override
    public final void F(wn6 wn6Var, long j, long j2, int i) {
    }
}
