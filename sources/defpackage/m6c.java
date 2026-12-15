package defpackage;
public enum m6c extends t6c {
    public m6c() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            o4c o4cVar = t6c.a;
            if (d != '>') {
                if (d != 65535) {
                    d4cVar.m(this);
                    d4cVar.c = t6c.D0;
                    return;
                }
                d4cVar.l(this);
                d4cVar.j();
                d4cVar.c = o4cVar;
                return;
            }
            d4cVar.j();
            d4cVar.c = o4cVar;
        }
    }
}
