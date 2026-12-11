package defpackage;
public enum k4c extends a5c {
    public k4c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        b2c b2cVar = k2cVar.m;
        char d = rl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                v2c v2cVar = a5c.a;
                if (d != '>') {
                    if (d != 65535) {
                        b2cVar.f.append(d);
                        return;
                    }
                    k2cVar.l(this);
                    k2cVar.j();
                    k2cVar.c = v2cVar;
                    return;
                }
                k2cVar.m(this);
                k2cVar.j();
                k2cVar.c = v2cVar;
                return;
            }
            k2cVar.c = a5c.w0;
            return;
        }
        k2cVar.m(this);
        b2cVar.f.append((char) 65533);
    }
}
