package defpackage;
public final class fz2 {
    public final ez2 a;
    public long b;
    public boolean c;
    public final od2 d = new od2(this, (byte) 19);

    public fz2(ez2 ez2Var) {
        this.a = ez2Var;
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
        od2 od2Var = this.d;
        gl.r(od2Var);
        gl.e3(od2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        gl.r(this.d);
    }
}
