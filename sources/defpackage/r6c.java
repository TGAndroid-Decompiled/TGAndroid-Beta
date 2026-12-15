package defpackage;
public enum r6c extends a7c {
    public r6c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        a4c a4cVar = k4cVar.m;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\"') {
                v4c v4cVar = a7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        a4cVar.g.append(d);
                        return;
                    }
                    k4cVar.l(this);
                    k4cVar.j();
                    k4cVar.c = v4cVar;
                    return;
                }
                k4cVar.m(this);
                k4cVar.j();
                k4cVar.c = v4cVar;
                return;
            }
            k4cVar.c = a7c.C0;
            return;
        }
        k4cVar.m(this);
        a4cVar.g.append((char) 65533);
    }
}
