package defpackage;
public enum a6c extends c7c {
    public a6c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        b4c b4cVar = m4cVar.n;
        char d = ul1Var.d();
        b6c b6cVar = c7c.k0;
        if (d != 0) {
            if (d != '-') {
                x4c x4cVar = c7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        b4cVar.e.append(d);
                        m4cVar.c = b6cVar;
                        return;
                    }
                    m4cVar.l(this);
                    m4cVar.i();
                    m4cVar.c = x4cVar;
                    return;
                }
                m4cVar.m(this);
                m4cVar.i();
                m4cVar.c = x4cVar;
                return;
            }
            m4cVar.c = c7c.j0;
            return;
        }
        m4cVar.m(this);
        b4cVar.e.append((char) 65533);
        m4cVar.c = b6cVar;
    }
}
