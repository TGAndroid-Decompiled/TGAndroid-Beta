package defpackage;
public enum e4c extends a5c {
    public e4c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        f4c f4cVar = a5c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    k2cVar.m(this);
                    k2cVar.c = f4cVar;
                    return;
                }
                k2cVar.l(this);
            }
            k2cVar.m(this);
            k2cVar.m.s();
            k2cVar.j();
            k2cVar.c = a5c.a;
            return;
        }
        k2cVar.c = f4cVar;
    }
}
