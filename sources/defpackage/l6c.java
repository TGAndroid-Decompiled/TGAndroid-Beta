package defpackage;
public enum l6c extends t6c {
    public l6c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        t3c t3cVar = d4cVar.m;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\'') {
                o4c o4cVar = t6c.a;
                if (d != '>') {
                    if (d != 65535) {
                        t3cVar.g.append(d);
                        return;
                    }
                    d4cVar.l(this);
                    d4cVar.j();
                    d4cVar.c = o4cVar;
                    return;
                }
                d4cVar.m(this);
                d4cVar.j();
                d4cVar.c = o4cVar;
                return;
            }
            d4cVar.c = t6c.C0;
            return;
        }
        d4cVar.m(this);
        t3cVar.g.append((char) 65533);
    }
}
