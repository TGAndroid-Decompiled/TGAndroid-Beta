package defpackage;
public enum a9c extends t9c {
    public a9c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        boolean j = rl1Var.j();
        o7c o7cVar = t9c.a;
        if (j) {
            d7cVar.l(this);
            d7cVar.j();
            d7cVar.c = o7cVar;
        } else if (rl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            rl1Var.a();
        } else if (rl1Var.m('>')) {
            d7cVar.j();
            d7cVar.a(o7cVar);
        } else if (rl1Var.l("PUBLIC")) {
            d7cVar.c = t9c.s0;
        } else if (rl1Var.l("SYSTEM")) {
            d7cVar.c = t9c.y0;
        } else {
            d7cVar.m(this);
            d7cVar.a(t9c.D0);
        }
    }
}
