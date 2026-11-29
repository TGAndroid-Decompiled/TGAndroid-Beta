package defpackage;
public final class h7c implements b16, a16 {
    public final b8c a;
    public final s67 b;
    public final v21 c;
    public final fq2 d;

    public h7c(b8c b8cVar, s67 s67Var, v21 v21Var, fq2 fq2Var) {
        this.a = b8cVar;
        this.b = s67Var;
        this.c = v21Var;
        this.d = fq2Var;
    }

    @Override
    public final void a(String str) {
        hm.c3(new pza(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override
    public final void n(Exception exc) {
        hm.c3(new gwa(this.a, this.b, this.c, this.d, (byte) 16));
    }
}
