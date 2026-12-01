package defpackage;
public final class g9c implements g26, f26 {
    public final aac a;
    public final z77 b;
    public final h21 c;
    public final cq2 d;

    public g9c(aac aacVar, z77 z77Var, h21 h21Var, cq2 cq2Var) {
        this.a = aacVar;
        this.b = z77Var;
        this.c = h21Var;
        this.d = cq2Var;
    }

    @Override
    public final void a(String str) {
        gl.d3(new p1b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override
    public final void o(Exception exc) {
        gl.d3(new dxa(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
