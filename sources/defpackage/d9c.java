package defpackage;
public enum d9c extends t9c {
    public d9c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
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
                        u6cVar.f.append(d);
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
            d7cVar.c = t9c.w0;
            return;
        }
        d7cVar.m(this);
        u6cVar.f.append((char) 65533);
    }
}
