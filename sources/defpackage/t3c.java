package defpackage;
public enum t3c extends m4c {
    public t3c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        boolean j = pl1Var.j();
        h2c h2cVar = m4c.a;
        if (j) {
            w1cVar.l(this);
            w1cVar.j();
            w1cVar.c = h2cVar;
        } else if (pl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            pl1Var.a();
        } else if (pl1Var.m('>')) {
            w1cVar.j();
            w1cVar.a(h2cVar);
        } else if (pl1Var.l("PUBLIC")) {
            w1cVar.c = m4c.s0;
        } else if (pl1Var.l("SYSTEM")) {
            w1cVar.c = m4c.y0;
        } else {
            w1cVar.m(this);
            w1cVar.a(m4c.D0);
        }
    }
}
