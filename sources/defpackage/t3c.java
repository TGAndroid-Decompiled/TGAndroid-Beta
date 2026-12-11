package defpackage;
public enum t3c extends a5c {
    public t3c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        l3c l3cVar = a5c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                v2c v2cVar = a5c.a;
                if (d != '>') {
                    if (d != 65535) {
                        k2cVar.m(this);
                        rl1Var.q();
                        k2cVar.c = l3cVar;
                        return;
                    }
                    k2cVar.l(this);
                    k2cVar.c = v2cVar;
                    return;
                }
                k2cVar.k();
                k2cVar.c = v2cVar;
                return;
            }
            k2cVar.c = a5c.f0;
            return;
        }
        k2cVar.c = l3cVar;
    }
}
