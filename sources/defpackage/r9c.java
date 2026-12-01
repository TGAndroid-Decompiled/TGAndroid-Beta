package defpackage;
public final class r9c implements g26, f26 {
    public final gac a;
    public final z77 b;
    public final long c;
    public final int d;

    public r9c(gac gacVar, z77 z77Var, long j, int i) {
        this.a = gacVar;
        this.b = z77Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        gl.d3(new n9c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void l(Exception exc) {
        gl.d3(new bb7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
