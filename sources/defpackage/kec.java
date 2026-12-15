package defpackage;
public final class kec implements p56, o56 {
    public final afc a;
    public final xa7 b;
    public final long c;
    public final int d;

    public kec(afc afcVar, xa7 xa7Var, long j, int i) {
        this.a = afcVar;
        this.b = xa7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        bm.f3(new gec(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void k(Exception exc) {
        bm.f3(new de7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
