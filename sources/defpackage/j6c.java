package defpackage;
public enum j6c extends c7c {
    public j6c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        x4c x4cVar = c7c.a;
        if (j) {
            m4cVar.l(this);
            m4cVar.j();
            m4cVar.c = x4cVar;
        } else if (ul1Var.n('\t', '\n', '\r', '\f', ' ')) {
            ul1Var.a();
        } else if (ul1Var.m('>')) {
            m4cVar.j();
            m4cVar.a(x4cVar);
        } else if (ul1Var.l("PUBLIC")) {
            m4cVar.c = c7c.s0;
        } else if (ul1Var.l("SYSTEM")) {
            m4cVar.c = c7c.y0;
        } else {
            m4cVar.m(this);
            m4cVar.a(c7c.D0);
        }
    }
}
