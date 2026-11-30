package defpackage;
public final class e8c implements j16, i16 {
    public final y8c a;
    public final a77 b;
    public final w11 c;
    public final jp2 d;

    public e8c(y8c y8cVar, a77 a77Var, w11 w11Var, jp2 jp2Var) {
        this.a = y8cVar;
        this.b = a77Var;
        this.c = w11Var;
        this.d = jp2Var;
    }

    @Override
    public final void a(String str) {
        hl.d3(new o0b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override
    public final void n(Exception exc) {
        hl.d3(new cwa(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
