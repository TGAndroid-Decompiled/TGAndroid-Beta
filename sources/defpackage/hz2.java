package defpackage;
public final class hz2 {
    public final gz2 a;
    public long b;
    public boolean c;
    public final rd2 d = new rd2(this, (byte) 19);

    public hz2(gz2 gz2Var) {
        this.a = gz2Var;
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
        rd2 rd2Var = this.d;
        hm.r(rd2Var);
        hm.d3(rd2Var, 1000L);
    }

    public final void b() {
        this.c = false;
        hm.r(this.d);
    }
}
