package defpackage;
public final class j8c implements j16, i16 {
    public final y8c a;
    public final a77 b;
    public final long c;
    public final int d;

    public j8c(y8c y8cVar, a77 a77Var, long j, int i) {
        this.a = y8cVar;
        this.b = a77Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        hl.d3(new f8c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void n(Exception exc) {
        hl.d3(new aa7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
