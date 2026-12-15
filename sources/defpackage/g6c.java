package defpackage;
public enum g6c extends c7c {
    public g6c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        h6c h6cVar = c7c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    m4cVar.m(this);
                    m4cVar.c = h6cVar;
                    return;
                }
                m4cVar.l(this);
            }
            m4cVar.m(this);
            m4cVar.m.s();
            m4cVar.j();
            m4cVar.c = c7c.a;
            return;
        }
        m4cVar.c = h6cVar;
    }
}
