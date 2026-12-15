package defpackage;
public enum r5c extends c7c {
    public r5c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        String g = ul1Var.g(c7c.G0);
        int length = g.length();
        g4c g4cVar = m4cVar.i;
        if (length > 0) {
            g4cVar.w(g);
        } else {
            g4cVar.j = true;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        m4cVar.i.v(d);
                        return;
                    }
                    m4cVar.l(this);
                    m4cVar.c = c7c.a;
                    return;
                }
                int[] c = m4cVar.c('\"', true);
                g4c g4cVar2 = m4cVar.i;
                if (c != null) {
                    g4cVar2.x(c);
                    return;
                } else {
                    g4cVar2.v('&');
                    return;
                }
            }
            m4cVar.c = c7c.e0;
            return;
        }
        m4cVar.m(this);
        m4cVar.i.v((char) 65533);
    }
}
