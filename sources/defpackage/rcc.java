package defpackage;
public final class rcc implements t46, s46 {
    public final hdc a;
    public final ca7 b;
    public final long c;
    public final int d;

    public rcc(hdc hdcVar, ca7 ca7Var, long j, int i) {
        this.a = hdcVar;
        this.b = ca7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        am.f3(new ncc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void r(Exception exc) {
        am.f3(new gd7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
