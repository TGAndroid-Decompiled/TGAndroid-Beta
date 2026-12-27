package defpackage;
public final class r23 {
    public final q23 a;
    public long b;
    public boolean c;
    public final xc2 d = new xc2(this, (byte) 21);

    public r23(q23 q23Var) {
        this.a = q23Var;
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
        xc2 xc2Var = this.d;
        an.r(xc2Var);
        an.i3(xc2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        an.r(this.d);
    }
}
