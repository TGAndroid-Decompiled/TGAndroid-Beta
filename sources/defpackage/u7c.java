package defpackage;
public enum u7c extends t9c {
    public u7c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            d7cVar.e();
            d7cVar.h.append(rl1Var.i());
            d7cVar.h("<" + rl1Var.i());
            d7cVar.a(t9c.R);
        } else if (rl1Var.m('/')) {
            d7cVar.e();
            d7cVar.a(t9c.P);
        } else {
            d7cVar.f('<');
            d7cVar.c = t9c.L;
        }
    }
}
