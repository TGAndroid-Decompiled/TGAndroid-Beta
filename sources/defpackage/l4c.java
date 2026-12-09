package defpackage;
public enum l4c extends g5c {
    public l4c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        h2c h2cVar = q2cVar.m;
        boolean o = ul1Var.o();
        m4c m4cVar = g5c.q0;
        if (o) {
            h2cVar.s();
            q2cVar.c = m4cVar;
            return;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        h2cVar.s();
                        h2cVar.e.append(d);
                        q2cVar.c = m4cVar;
                        return;
                    }
                    return;
                }
                q2cVar.l(this);
                h2cVar.s();
                q2cVar.j();
                q2cVar.c = g5c.a;
                return;
            }
            return;
        }
        q2cVar.m(this);
        h2cVar.s();
        h2cVar.e.append((char) 65533);
        q2cVar.c = m4cVar;
    }
}
