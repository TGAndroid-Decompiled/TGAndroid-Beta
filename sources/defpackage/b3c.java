package defpackage;
public enum b3c extends m4c {
    public b3c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        String g = pl1Var.g(m4c.G0);
        int length = g.length();
        r1c r1cVar = w1cVar.i;
        if (length > 0) {
            r1cVar.w(g);
        } else {
            r1cVar.j = true;
        }
        char d = pl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        w1cVar.i.v(d);
                        return;
                    }
                    w1cVar.l(this);
                    w1cVar.c = m4c.a;
                    return;
                }
                int[] c = w1cVar.c('\"', true);
                r1c r1cVar2 = w1cVar.i;
                if (c != null) {
                    r1cVar2.x(c);
                    return;
                } else {
                    r1cVar2.v('&');
                    return;
                }
            }
            w1cVar.c = m4c.e0;
            return;
        }
        w1cVar.m(this);
        w1cVar.i.v((char) 65533);
    }
}
