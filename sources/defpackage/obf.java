package defpackage;
public final class obf implements s26, r26 {
    public final ecf a;
    public final z77 b;
    public final long c;
    public final int d;

    public obf(ecf ecfVar, z77 z77Var, long j, int i) {
        this.a = ecfVar;
        this.b = z77Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        pm.h3(new ibf(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void m(Exception exc) {
        pm.h3(new bb7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
