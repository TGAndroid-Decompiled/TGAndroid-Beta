package defpackage;
public enum f3c extends m4c {
    public f3c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        x2c x2cVar = m4c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                h2c h2cVar = m4c.a;
                if (d != '>') {
                    if (d != 65535) {
                        w1cVar.m(this);
                        pl1Var.q();
                        w1cVar.c = x2cVar;
                        return;
                    }
                    w1cVar.l(this);
                    w1cVar.c = h2cVar;
                    return;
                }
                w1cVar.k();
                w1cVar.c = h2cVar;
                return;
            }
            w1cVar.c = m4c.f0;
            return;
        }
        w1cVar.c = x2cVar;
    }
}
