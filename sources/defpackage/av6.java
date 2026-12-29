package defpackage;

import android.os.Trace;
public final class av6 implements xgf {
    public final lu6 a;
    public final int b;
    public final dv6 c;

    public av6(dv6 dv6Var, lu6 lu6Var, int i, long j) {
        this.c = dv6Var;
        this.a = lu6Var;
        this.b = i;
    }

    @Override
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.f(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
