package defpackage;
public final class gbf implements s26, r26 {
    public final ecf a;
    public final z77 b;
    public final d31 c;
    public final hp2 d;

    public gbf(ecf ecfVar, z77 z77Var, d31 d31Var, hp2 hp2Var) {
        this.a = ecfVar;
        this.b = z77Var;
        this.c = d31Var;
        this.d = hp2Var;
    }

    @Override
    public final void a(String str) {
        pm.h3(new iza(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override
    public final void m(Exception exc) {
        pm.h3(new cva(this.a, this.b, this.c, this.d, (byte) 19));
    }
}
