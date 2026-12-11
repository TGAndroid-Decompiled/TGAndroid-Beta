package defpackage;
public enum h4c extends a5c {
    public h4c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        boolean j = rl1Var.j();
        v2c v2cVar = a5c.a;
        if (j) {
            k2cVar.l(this);
            k2cVar.j();
            k2cVar.c = v2cVar;
        } else if (rl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            rl1Var.a();
        } else if (rl1Var.m('>')) {
            k2cVar.j();
            k2cVar.a(v2cVar);
        } else if (rl1Var.l("PUBLIC")) {
            k2cVar.c = a5c.s0;
        } else if (rl1Var.l("SYSTEM")) {
            k2cVar.c = a5c.y0;
        } else {
            k2cVar.m(this);
            k2cVar.a(a5c.D0);
        }
    }
}
