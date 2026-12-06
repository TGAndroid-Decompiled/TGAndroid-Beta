package defpackage;
public enum q3c extends m4c {
    public q3c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        r3c r3cVar = m4c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    w1cVar.m(this);
                    w1cVar.c = r3cVar;
                    return;
                }
                w1cVar.l(this);
            }
            w1cVar.m(this);
            w1cVar.m.s();
            w1cVar.j();
            w1cVar.c = m4c.a;
            return;
        }
        w1cVar.c = r3cVar;
    }
}
