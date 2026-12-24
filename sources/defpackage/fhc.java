package defpackage;
public final class fhc implements g66, f66 {
    public final aic a;
    public final fc7 b;
    public final b31 c;
    public final ir2 d;

    public fhc(aic aicVar, fc7 fc7Var, b31 b31Var, ir2 ir2Var) {
        this.a = aicVar;
        this.b = fc7Var;
        this.c = b31Var;
        this.d = ir2Var;
    }

    @Override
    public final void a(String str) {
        bm.g3(new y7b(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override
    public final void l(Exception exc) {
        bm.g3(new x3b(this.a, this.b, this.c, this.d, (byte) 18));
    }
}
