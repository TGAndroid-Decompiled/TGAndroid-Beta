package defpackage;
public final class j9c implements h26, g26 {
    public final dac a;
    public final a87 b;
    public final h21 c;
    public final cq2 d;

    public j9c(dac dacVar, a87 a87Var, h21 h21Var, cq2 cq2Var) {
        this.a = dacVar;
        this.b = a87Var;
        this.c = h21Var;
        this.d = cq2Var;
    }

    @Override
    public final void a(String str) {
        gl.d3(new s1b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override
    public final void o(Exception exc) {
        gl.d3(new gxa(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
