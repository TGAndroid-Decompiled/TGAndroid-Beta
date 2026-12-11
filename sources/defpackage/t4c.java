package defpackage;
public enum t4c extends a5c {
    public t4c() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            v2c v2cVar = a5c.a;
            if (d != '>') {
                if (d != 65535) {
                    k2cVar.m(this);
                    k2cVar.c = a5c.D0;
                    return;
                }
                k2cVar.l(this);
                k2cVar.j();
                k2cVar.c = v2cVar;
                return;
            }
            k2cVar.j();
            k2cVar.c = v2cVar;
        }
    }
}
