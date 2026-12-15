package defpackage;
public enum a5c extends c7c {
    public a5c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            m4cVar.l(this);
            m4cVar.c = c7c.a;
            return;
        }
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    m4cVar.h(ul1Var.g('-', '<', 0));
                    return;
                } else {
                    m4cVar.a(c7c.O);
                    return;
                }
            }
            m4cVar.f('-');
            m4cVar.a(c7c.M);
            return;
        }
        m4cVar.m(this);
        ul1Var.a();
        m4cVar.f((char) 65533);
    }
}
