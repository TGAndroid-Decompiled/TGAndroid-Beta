package defpackage;
public enum g4c extends a5c {
    public g4c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        b2c b2cVar = k2cVar.m;
        if (rl1Var.o()) {
            b2cVar.e.append(rl1Var.e());
            return;
        }
        char d = rl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                v2c v2cVar = a5c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            b2cVar.e.append(d);
                            return;
                        }
                    } else {
                        k2cVar.l(this);
                        k2cVar.j();
                        k2cVar.c = v2cVar;
                        return;
                    }
                } else {
                    k2cVar.j();
                    k2cVar.c = v2cVar;
                    return;
                }
            }
            k2cVar.c = a5c.r0;
            return;
        }
        k2cVar.m(this);
        b2cVar.e.append((char) 65533);
    }
}
