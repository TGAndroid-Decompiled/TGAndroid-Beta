package defpackage;
public enum a7c extends c7c {
    public a7c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (ul1Var.o()) {
                        m4cVar.d(true);
                        m4cVar.c = c7c.r;
                        return;
                    }
                    m4cVar.m(this);
                    m4cVar.f('<');
                    m4cVar.c = c7c.a;
                    return;
                }
                m4cVar.a(c7c.g0);
                return;
            }
            m4cVar.a(c7c.n);
            return;
        }
        m4cVar.a(c7c.h0);
    }
}
