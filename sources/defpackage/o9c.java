package defpackage;
public final class o9c implements h26, g26 {
    public final dac a;
    public final a87 b;
    public final long c;
    public final int d;

    public o9c(dac dacVar, a87 a87Var, long j, int i) {
        this.a = dacVar;
        this.b = a87Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        gl.d3(new k9c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void o(Exception exc) {
        gl.d3(new bb7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
