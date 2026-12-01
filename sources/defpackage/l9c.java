package defpackage;
public final class l9c implements g26, f26 {
    public final aac a;
    public final z77 b;
    public final long c;
    public final int d;

    public l9c(aac aacVar, z77 z77Var, long j, int i) {
        this.a = aacVar;
        this.b = z77Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        gl.d3(new h9c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void o(Exception exc) {
        gl.d3(new bb7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
