package defpackage;
public enum s5c extends c7c {
    public s5c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        String g = ul1Var.g(c7c.F0);
        int length = g.length();
        g4c g4cVar = m4cVar.i;
        if (length > 0) {
            g4cVar.w(g);
        } else {
            g4cVar.j = true;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        m4cVar.i.v(d);
                        return;
                    } else {
                        m4cVar.c = c7c.e0;
                        return;
                    }
                }
                int[] c = m4cVar.c('\'', true);
                g4c g4cVar2 = m4cVar.i;
                if (c != null) {
                    g4cVar2.x(c);
                    return;
                } else {
                    g4cVar2.v('&');
                    return;
                }
            }
            m4cVar.l(this);
            m4cVar.c = c7c.a;
            return;
        }
        m4cVar.m(this);
        m4cVar.i.v((char) 65533);
    }
}
