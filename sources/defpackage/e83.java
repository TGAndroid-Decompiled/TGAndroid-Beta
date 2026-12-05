package defpackage;

import java.io.IOException;
public final class e83 implements we6 {
    public final h83 a;

    public e83(h83 h83Var) {
        this.a = h83Var;
    }

    public final void a() {
        long j;
        h83 h83Var = this.a;
        synchronized (fqd.b) {
            if (fqd.c) {
                j = fqd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        h83Var.N = j;
        h83Var.z(true);
    }

    @Override
    public final xe6 d2(ze6 ze6Var, long j, long j2, IOException iOException, int i) {
        q48 q48Var = (q48) ze6Var;
        h83 h83Var = this.a;
        xp xpVar = h83Var.r;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        xpVar.t(new ue6(te6Var), q48Var.c, iOException, true);
        h83Var.n.getClass();
        h83Var.y(iOException);
        return z17.y;
    }

    @Override
    public final void f0(ze6 ze6Var, long j, long j2) {
        q48 q48Var = (q48) ze6Var;
        h83 h83Var = this.a;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        h83Var.n.getClass();
        h83Var.r.q(ue6Var, q48Var.c);
        h83Var.N = ((Long) q48Var.f).longValue() - j;
        h83Var.z(true);
    }

    @Override
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        this.a.x((q48) ze6Var, j, j2);
    }

    @Override
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
    }
}
