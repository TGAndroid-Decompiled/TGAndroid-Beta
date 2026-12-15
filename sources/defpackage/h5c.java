package defpackage;
public enum h5c extends c7c {
    public h5c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        m4cVar.h(ul1Var.g('-', '<', 0));
                        return;
                    }
                    m4cVar.l(this);
                    m4cVar.c = c7c.a;
                    return;
                }
                m4cVar.f(i);
                m4cVar.a(c7c.V);
                return;
            }
            m4cVar.f(i);
            m4cVar.a(c7c.T);
            return;
        }
        m4cVar.m(this);
        ul1Var.a();
        m4cVar.f((char) 65533);
    }
}
