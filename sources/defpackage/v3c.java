package defpackage;
public enum v3c extends g5c {
    public v3c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String g = ul1Var.g(g5c.G0);
        int length = g.length();
        l2c l2cVar = q2cVar.i;
        if (length > 0) {
            l2cVar.w(g);
        } else {
            l2cVar.j = true;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        q2cVar.i.v(d);
                        return;
                    }
                    q2cVar.l(this);
                    q2cVar.c = g5c.a;
                    return;
                }
                int[] c = q2cVar.c('\"', true);
                l2c l2cVar2 = q2cVar.i;
                if (c != null) {
                    l2cVar2.x(c);
                    return;
                } else {
                    l2cVar2.v('&');
                    return;
                }
            }
            q2cVar.c = g5c.e0;
            return;
        }
        q2cVar.m(this);
        q2cVar.i.v((char) 65533);
    }
}
