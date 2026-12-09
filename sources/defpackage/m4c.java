package defpackage;
public enum m4c extends g5c {
    public m4c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        h2c h2cVar = q2cVar.m;
        if (ul1Var.o()) {
            h2cVar.e.append(ul1Var.e());
            return;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                b3c b3cVar = g5c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            h2cVar.e.append(d);
                            return;
                        }
                    } else {
                        q2cVar.l(this);
                        q2cVar.j();
                        q2cVar.c = b3cVar;
                        return;
                    }
                } else {
                    q2cVar.j();
                    q2cVar.c = b3cVar;
                    return;
                }
            }
            q2cVar.c = g5c.r0;
            return;
        }
        q2cVar.m(this);
        h2cVar.e.append((char) 65533);
    }
}
