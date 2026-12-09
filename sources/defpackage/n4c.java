package defpackage;
public enum n4c extends g5c {
    public n4c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        b3c b3cVar = g5c.a;
        if (j) {
            q2cVar.l(this);
            q2cVar.j();
            q2cVar.c = b3cVar;
        } else if (ul1Var.n('\t', '\n', '\r', '\f', ' ')) {
            ul1Var.a();
        } else if (ul1Var.m('>')) {
            q2cVar.j();
            q2cVar.a(b3cVar);
        } else if (ul1Var.l("PUBLIC")) {
            q2cVar.c = g5c.s0;
        } else if (ul1Var.l("SYSTEM")) {
            q2cVar.c = g5c.y0;
        } else {
            q2cVar.m(this);
            q2cVar.a(g5c.D0);
        }
    }
}
