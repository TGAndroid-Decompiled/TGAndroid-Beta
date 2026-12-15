package defpackage;
public enum h6c extends a7c {
    public h6c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        v4c v4cVar = a7c.a;
        if (j) {
            k4cVar.l(this);
            k4cVar.j();
            k4cVar.c = v4cVar;
        } else if (ul1Var.n('\t', '\n', '\r', '\f', ' ')) {
            ul1Var.a();
        } else if (ul1Var.m('>')) {
            k4cVar.j();
            k4cVar.a(v4cVar);
        } else if (ul1Var.l("PUBLIC")) {
            k4cVar.c = a7c.s0;
        } else if (ul1Var.l("SYSTEM")) {
            k4cVar.c = a7c.y0;
        } else {
            k4cVar.m(this);
            k4cVar.a(a7c.D0);
        }
    }
}
