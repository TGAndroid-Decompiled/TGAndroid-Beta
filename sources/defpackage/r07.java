package defpackage;

import android.os.Trace;
public final class r07 implements ome {
    public final c07 a;
    public final int b;
    public final u07 c;

    public r07(u07 u07Var, c07 c07Var, int i, long j) {
        this.c = u07Var;
        this.a = c07Var;
        this.b = i;
    }

    @Override
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.i(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
