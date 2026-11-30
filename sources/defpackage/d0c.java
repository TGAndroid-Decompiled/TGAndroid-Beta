package defpackage;
public enum d0c extends p0c {
    public d0c() {
        super("BetweenDoctypePublicAndSystemIdentifiers", 59);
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
        }
    }
}
