package defpackage;

import android.os.Trace;
public final class k07 implements x1d {
    public final vz6 a;
    public final int b;
    public final n07 c;

    public k07(n07 n07Var, vz6 vz6Var, int i, long j) {
        this.c = n07Var;
        this.a = vz6Var;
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
