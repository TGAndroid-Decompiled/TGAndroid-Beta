package defpackage;

import java.io.IOException;
public final class l73 implements qd6 {
    public final o73 a;

    public l73(o73 o73Var) {
        this.a = o73Var;
    }

    public final void a() {
        long j;
        o73 o73Var = this.a;
        synchronized (mnd.b) {
            if (mnd.c) {
                j = mnd.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        o73Var.N = j;
        o73Var.z(true);
    }

    @Override
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        o28 o28Var = (o28) td6Var;
        o73 o73Var = this.a;
        jp jpVar = o73Var.r;
        nd6 nd6Var = new nd6(o28Var.a, o28Var.b, j);
        x6b x6bVar = o28Var.d;
        nd6Var.d = x6bVar.c;
        nd6Var.e = x6bVar.d;
        nd6Var.f = j2;
        nd6Var.g = x6bVar.b;
        jpVar.s(new od6(nd6Var), o28Var.c, iOException, true);
        o73Var.n.getClass();
        o73Var.y(iOException);
        return u07.y;
    }

    @Override
    public final void g0(td6 td6Var, long j, long j2) {
        o28 o28Var = (o28) td6Var;
        o73 o73Var = this.a;
        nd6 nd6Var = new nd6(o28Var.a, o28Var.b, j);
        x6b x6bVar = o28Var.d;
        nd6Var.d = x6bVar.c;
        nd6Var.e = x6bVar.d;
        nd6Var.f = j2;
        nd6Var.g = x6bVar.b;
        od6 od6Var = new od6(nd6Var);
        o73Var.n.getClass();
        o73Var.r.p(od6Var, o28Var.c);
        o73Var.N = ((Long) o28Var.f).longValue() - j;
        o73Var.z(true);
    }

    @Override
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        this.a.x((o28) td6Var, j, j2);
    }

    @Override
    public final void W0(td6 td6Var, long j, long j2, int i) {
    }
}
