package defpackage;
public enum k4c extends g5c {
    public k4c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        l4c l4cVar = g5c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    q2cVar.m(this);
                    q2cVar.c = l4cVar;
                    return;
                }
                q2cVar.l(this);
            }
            q2cVar.m(this);
            q2cVar.m.s();
            q2cVar.j();
            q2cVar.c = g5c.a;
            return;
        }
        q2cVar.c = l4cVar;
    }
}
