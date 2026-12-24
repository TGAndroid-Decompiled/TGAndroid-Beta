package defpackage;
public enum k9c extends t9c {
    public k9c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        u6c u6cVar = d7cVar.m;
        char d = rl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                o7c o7cVar = t9c.a;
                if (d != '>') {
                    if (d != 65535) {
                        u6cVar.g.append(d);
                        return;
                    }
                    d7cVar.l(this);
                    d7cVar.j();
                    d7cVar.c = o7cVar;
                    return;
                }
                d7cVar.m(this);
                d7cVar.j();
                d7cVar.c = o7cVar;
                return;
            }
            d7cVar.c = t9c.C0;
            return;
        }
        d7cVar.m(this);
        u6cVar.g.append((char) 65533);
    }
}
