package defpackage;
public enum n6c extends e7c {
    public n6c() {
        super("BeforeDoctypePublicIdentifier", 55);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    z4c z4cVar = e7c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            o4cVar.m(this);
                            o4cVar.c = e7c.D0;
                            return;
                        }
                        o4cVar.l(this);
                        o4cVar.j();
                        o4cVar.c = z4cVar;
                        return;
                    }
                    o4cVar.m(this);
                    o4cVar.j();
                    o4cVar.c = z4cVar;
                    return;
                }
                o4cVar.c = e7c.v0;
                return;
            }
            o4cVar.c = e7c.u0;
        }
    }
}
