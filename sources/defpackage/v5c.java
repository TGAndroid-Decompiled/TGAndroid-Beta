package defpackage;
public enum v5c extends c7c {
    public v5c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        n5c n5cVar = c7c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                x4c x4cVar = c7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        m4cVar.m(this);
                        ul1Var.q();
                        m4cVar.c = n5cVar;
                        return;
                    }
                    m4cVar.l(this);
                    m4cVar.c = x4cVar;
                    return;
                }
                m4cVar.k();
                m4cVar.c = x4cVar;
                return;
            }
            m4cVar.c = c7c.f0;
            return;
        }
        m4cVar.c = n5cVar;
    }
}
