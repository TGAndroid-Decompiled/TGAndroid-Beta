package defpackage;
public enum t6c extends a7c {
    public t6c() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            v4c v4cVar = a7c.a;
            if (d != '>') {
                if (d != 65535) {
                    k4cVar.m(this);
                    k4cVar.c = a7c.D0;
                    return;
                }
                k4cVar.l(this);
                k4cVar.j();
                k4cVar.c = v4cVar;
                return;
            }
            k4cVar.j();
            k4cVar.c = v4cVar;
        }
    }
}
