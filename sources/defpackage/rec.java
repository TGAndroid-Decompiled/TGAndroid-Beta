package defpackage;
public final class rec implements r56, q56 {
    public final hfc a;
    public final ab7 b;
    public final long c;
    public final int d;

    public rec(hfc hfcVar, ab7 ab7Var, long j, int i) {
        this.a = hfcVar;
        this.b = ab7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        bm.f3(new nec(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new ge7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
