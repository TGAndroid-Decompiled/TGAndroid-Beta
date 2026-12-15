package defpackage;
public enum t5c extends c7c {
    public t5c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        m4cVar.h(ul1Var.g('&', '<', 0));
                        return;
                    } else {
                        m4cVar.g(new d4c());
                        return;
                    }
                }
                m4cVar.a(c7c.s);
                return;
            }
            m4cVar.a(c7c.d);
            return;
        }
        m4cVar.m(this);
        ul1Var.a();
        m4cVar.f((char) 65533);
    }
}
