package defpackage;

import android.os.Trace;
public final class oz6 implements y0d {
    public final zy6 a;
    public final int b;
    public final rz6 c;

    public oz6(rz6 rz6Var, zy6 zy6Var, int i, long j) {
        this.c = rz6Var;
        this.a = zy6Var;
        this.b = i;
    }

    @Override
    public final void a(long j) {
        this.c.S0(this.a, this.b, j);
    }

    @Override
    public final void b() {
        Trace.beginSection("dropVideoBuffer");
        this.a.g(this.b);
        Trace.endSection();
        this.c.Y0(0, 1);
    }
}
