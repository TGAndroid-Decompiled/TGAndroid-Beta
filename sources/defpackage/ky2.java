package defpackage;
public final class ky2 {
    public final jy2 a;
    public long b;
    public boolean c;
    public final ee2 d = new ee2(this, (byte) 17);

    public ky2(jy2 jy2Var) {
        this.a = jy2Var;
    }

    public final void a(long j) {
        if (this.c && this.b == j) {
            return;
        }
        this.b = j;
        if (j <= 0) {
            b();
            return;
        }
        this.c = true;
        ee2 ee2Var = this.d;
        gl.r(ee2Var);
        gl.e3(ee2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        gl.r(this.d);
    }
}
