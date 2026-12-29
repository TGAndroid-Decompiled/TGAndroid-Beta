package defpackage;
public final class g3f implements d66, c66 {
    public final x3f a;
    public final dc7 b;
    public final long c;
    public final int d;

    public g3f(x3f x3fVar, dc7 dc7Var, long j, int i) {
        this.a = x3fVar;
        this.b = dc7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        nm.h3(new a3f(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void l(Exception exc) {
        nm.h3(new ef7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
