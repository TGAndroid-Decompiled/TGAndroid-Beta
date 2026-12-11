package defpackage;
public enum f4c extends a5c {
    public f4c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        b2c b2cVar = k2cVar.m;
        boolean o = rl1Var.o();
        g4c g4cVar = a5c.q0;
        if (o) {
            b2cVar.s();
            k2cVar.c = g4cVar;
            return;
        }
        char d = rl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        b2cVar.s();
                        b2cVar.e.append(d);
                        k2cVar.c = g4cVar;
                        return;
                    }
                    return;
                }
                k2cVar.l(this);
                b2cVar.s();
                k2cVar.j();
                k2cVar.c = a5c.a;
                return;
            }
            return;
        }
        k2cVar.m(this);
        b2cVar.s();
        b2cVar.e.append((char) 65533);
        k2cVar.c = g4cVar;
    }
}
