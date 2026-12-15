package defpackage;
public final class tec implements s56, r56 {
    public final jfc a;
    public final bb7 b;
    public final long c;
    public final int d;

    public tec(jfc jfcVar, bb7 bb7Var, long j, int i) {
        this.a = jfcVar;
        this.b = bb7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        bm.f3(new pec(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new he7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
