package defpackage;
public enum b5c extends c7c {
    public b5c() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            m4cVar.l(this);
            m4cVar.c = c7c.a;
            return;
        }
        char d = ul1Var.d();
        a5c a5cVar = c7c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    m4cVar.f(d);
                    m4cVar.c = a5cVar;
                    return;
                }
                m4cVar.c = c7c.O;
                return;
            }
            m4cVar.f(d);
            m4cVar.c = c7c.N;
            return;
        }
        m4cVar.m(this);
        m4cVar.f((char) 65533);
        m4cVar.c = a5cVar;
    }
}
