package defpackage;

import android.os.Trace;
public final class tt6 implements bdf {
    public final et6 a;
    public final int b;
    public final wt6 c;

    public tt6(wt6 wt6Var, et6 et6Var, int i, long j) {
        this.c = wt6Var;
        this.a = et6Var;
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
