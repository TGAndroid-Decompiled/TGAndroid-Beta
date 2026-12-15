package defpackage;
public enum v6c extends e7c {
    public v6c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        e4c e4cVar = o4cVar.m;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\"') {
                z4c z4cVar = e7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        e4cVar.g.append(d);
                        return;
                    }
                    o4cVar.l(this);
                    o4cVar.j();
                    o4cVar.c = z4cVar;
                    return;
                }
                o4cVar.m(this);
                o4cVar.j();
                o4cVar.c = z4cVar;
                return;
            }
            o4cVar.c = e7c.C0;
            return;
        }
        o4cVar.m(this);
        e4cVar.g.append((char) 65533);
    }
}
