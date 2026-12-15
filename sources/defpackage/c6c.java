package defpackage;
public enum c6c extends c7c {
    public c6c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        b4c b4cVar = m4cVar.n;
        char d = ul1Var.d();
        b6c b6cVar = c7c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = b4cVar.e;
                    sb.append('-');
                    sb.append(d);
                    m4cVar.c = b6cVar;
                    return;
                }
                m4cVar.l(this);
                m4cVar.i();
                m4cVar.c = c7c.a;
                return;
            }
            m4cVar.c = c7c.m0;
            return;
        }
        m4cVar.m(this);
        StringBuilder sb2 = b4cVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        m4cVar.c = b6cVar;
    }
}
