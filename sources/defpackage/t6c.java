package defpackage;
public enum t6c extends c7c {
    public t6c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        c4c c4cVar = m4cVar.m;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\"') {
                x4c x4cVar = c7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        c4cVar.g.append(d);
                        return;
                    }
                    m4cVar.l(this);
                    m4cVar.j();
                    m4cVar.c = x4cVar;
                    return;
                }
                m4cVar.m(this);
                m4cVar.j();
                m4cVar.c = x4cVar;
                return;
            }
            m4cVar.c = c7c.C0;
            return;
        }
        m4cVar.m(this);
        c4cVar.g.append((char) 65533);
    }
}
