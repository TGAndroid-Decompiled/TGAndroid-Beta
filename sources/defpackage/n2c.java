package defpackage;
public enum n2c extends m4c {
    public n2c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.o()) {
            w1cVar.e();
            w1cVar.h.append(pl1Var.i());
            w1cVar.h("<" + pl1Var.i());
            w1cVar.a(m4c.R);
        } else if (pl1Var.m('/')) {
            w1cVar.e();
            w1cVar.a(m4c.P);
        } else {
            w1cVar.f('<');
            w1cVar.c = m4c.L;
        }
    }
}
