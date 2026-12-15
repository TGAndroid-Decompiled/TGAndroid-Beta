package defpackage;
public enum k5c extends c7c {
    public k5c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        h5c h5cVar = c7c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            m4cVar.f(d);
                            m4cVar.c = h5cVar;
                            return;
                        }
                        m4cVar.l(this);
                        m4cVar.c = c7c.a;
                        return;
                    }
                    m4cVar.f(d);
                    m4cVar.c = c7c.f;
                    return;
                }
                m4cVar.f(d);
                m4cVar.c = c7c.V;
                return;
            }
            m4cVar.f(d);
            return;
        }
        m4cVar.m(this);
        m4cVar.f((char) 65533);
        m4cVar.c = h5cVar;
    }
}
