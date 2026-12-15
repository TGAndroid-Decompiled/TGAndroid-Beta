package defpackage;
public enum b6c extends c7c {
    public b6c() {
        super("Comment", 46);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        b4c b4cVar = m4cVar.n;
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    b4cVar.e.append(ul1Var.g('-', 0));
                    return;
                }
                m4cVar.l(this);
                m4cVar.i();
                m4cVar.c = c7c.a;
                return;
            }
            m4cVar.a(c7c.l0);
            return;
        }
        m4cVar.m(this);
        ul1Var.a();
        b4cVar.e.append((char) 65533);
    }
}
