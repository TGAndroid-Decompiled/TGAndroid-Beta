package defpackage;
public enum b3c extends a5c {
    public b3c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            k2cVar.e();
            k2cVar.h.append(rl1Var.i());
            k2cVar.h("<" + rl1Var.i());
            k2cVar.a(a5c.R);
        } else if (rl1Var.m('/')) {
            k2cVar.e();
            k2cVar.a(a5c.P);
        } else {
            k2cVar.f('<');
            k2cVar.c = a5c.L;
        }
    }
}
