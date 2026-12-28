package defpackage;
public final class sze implements b66, a66 {
    public final i0f a;
    public final xa7 b;
    public final long c;
    public final int d;

    public sze(i0f i0fVar, xa7 xa7Var, long j, int i) {
        this.a = i0fVar;
        this.b = xa7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        nm.h3(new oze(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void o(Exception exc) {
        nm.h3(new xd7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
