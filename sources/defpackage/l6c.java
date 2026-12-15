package defpackage;
public enum l6c extends e7c {
    public l6c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        z4c z4cVar = e7c.a;
        if (j) {
            o4cVar.l(this);
            o4cVar.j();
            o4cVar.c = z4cVar;
        } else if (ul1Var.n('\t', '\n', '\r', '\f', ' ')) {
            ul1Var.a();
        } else if (ul1Var.m('>')) {
            o4cVar.j();
            o4cVar.a(z4cVar);
        } else if (ul1Var.l("PUBLIC")) {
            o4cVar.c = e7c.s0;
        } else if (ul1Var.l("SYSTEM")) {
            o4cVar.c = e7c.y0;
        } else {
            o4cVar.m(this);
            o4cVar.a(e7c.D0);
        }
    }
}
