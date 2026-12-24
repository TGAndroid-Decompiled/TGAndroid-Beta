package defpackage;
public enum m8c extends t9c {
    public m8c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        e8c e8cVar = t9c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                o7c o7cVar = t9c.a;
                if (d != '>') {
                    if (d != 65535) {
                        d7cVar.m(this);
                        rl1Var.q();
                        d7cVar.c = e8cVar;
                        return;
                    }
                    d7cVar.l(this);
                    d7cVar.c = o7cVar;
                    return;
                }
                d7cVar.k();
                d7cVar.c = o7cVar;
                return;
            }
            d7cVar.c = t9c.f0;
            return;
        }
        d7cVar.c = e8cVar;
    }
}
