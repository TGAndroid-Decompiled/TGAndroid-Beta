package defpackage;
public final class i03 {
    public final h03 a;
    public long b;
    public boolean c;
    public final ab2 d = new ab2(this, (byte) 21);

    public i03(h03 h03Var) {
        this.a = h03Var;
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
        ab2 ab2Var = this.d;
        bm.r(ab2Var);
        bm.g3(ab2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        bm.r(this.d);
    }
}
