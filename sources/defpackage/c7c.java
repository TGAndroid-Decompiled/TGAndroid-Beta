package defpackage;
public final class c7c implements g06, f06 {
    public final r7c a;
    public final y57 b;
    public final long c;
    public final int d;

    public c7c(r7c r7cVar, y57 y57Var, long j, int i) {
        this.a = r7cVar;
        this.b = y57Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        gl.d3(new y6c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void l(Exception exc) {
        gl.d3(new y87(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
