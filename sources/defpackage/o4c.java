package defpackage;
public enum o4c extends g5c {
    public o4c() {
        super("AfterDoctypePublicKeyword", 54);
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
                            q2cVar.c = g5c.D0;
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
                q2cVar.c = g5c.v0;
                return;
            }
            q2cVar.m(this);
            q2cVar.c = g5c.u0;
            return;
        }
        q2cVar.c = g5c.t0;
    }
}
