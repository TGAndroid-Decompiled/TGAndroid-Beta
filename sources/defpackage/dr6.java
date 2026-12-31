package defpackage;

import android.os.Trace;
public final class dr6 implements apf {
    public final oq6 a;
    public final int b;
    public final gr6 c;

    public dr6(gr6 gr6Var, oq6 oq6Var, int i, long j) {
        this.c = gr6Var;
        this.a = oq6Var;
        this.b = i;
    }

    @Override
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.c(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
