package defpackage;
public enum b0c extends p0c {
    public b0c() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    kyb kybVar = p0c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            zxbVar.m(this);
                            zxbVar.c = p0c.D0;
                            return;
                        }
                        zxbVar.l(this);
                        zxbVar.j();
                        zxbVar.c = kybVar;
                        return;
                    }
                    zxbVar.j();
                    zxbVar.c = kybVar;
                    return;
                }
                zxbVar.m(this);
                zxbVar.c = p0c.B0;
                return;
            }
            zxbVar.m(this);
            zxbVar.c = p0c.A0;
            return;
        }
        zxbVar.c = p0c.x0;
    }
}
