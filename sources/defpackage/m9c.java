package defpackage;
public final class m9c implements g26, f26 {
    public final gac a;
    public final z77 b;
    public final h21 c;
    public final cq2 d;

    public m9c(gac gacVar, z77 z77Var, h21 h21Var, cq2 cq2Var) {
        this.a = gacVar;
        this.b = z77Var;
        this.c = h21Var;
        this.d = cq2Var;
    }

    @Override
    public final void a(String str) {
        gl.d3(new t1b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override
    public final void l(Exception exc) {
        gl.d3(new hxa(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
