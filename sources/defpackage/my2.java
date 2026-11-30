package defpackage;
public final class my2 {
    public final ly2 a;
    public long b;
    public boolean c;
    public final fe2 d = new fe2(this, (byte) 17);

    public my2(ly2 ly2Var) {
        this.a = ly2Var;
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
        fe2 fe2Var = this.d;
        hl.r(fe2Var);
        hl.e3(fe2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        hl.r(this.d);
    }
}
