package defpackage;
public enum v4c extends g5c {
    public v4c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    b3c b3cVar = g5c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            q2cVar.m(this);
                            q2cVar.j();
                            return;
                        }
                        q2cVar.l(this);
                        q2cVar.j();
                        q2cVar.c = b3cVar;
                        return;
                    }
                    q2cVar.m(this);
                    q2cVar.j();
                    q2cVar.c = b3cVar;
                    return;
                }
                q2cVar.m(this);
                q2cVar.c = g5c.B0;
                return;
            }
            q2cVar.m(this);
            q2cVar.c = g5c.A0;
            return;
        }
        q2cVar.c = g5c.z0;
    }
}
