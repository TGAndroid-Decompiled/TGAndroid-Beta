package defpackage;
public final class f03 {
    public final e03 a;
    public long b;
    public boolean c;
    public final je2 d = new je2(this, (byte) 19);

    public f03(e03 e03Var) {
        this.a = e03Var;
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
        je2 je2Var = this.d;
        am.r(je2Var);
        am.g3(je2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        am.r(this.d);
    }
}
