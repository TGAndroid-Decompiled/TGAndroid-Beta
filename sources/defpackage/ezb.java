package defpackage;
public enum ezb extends p0c {
    public ezb() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String g = kk1Var.g(p0c.G0);
        int length = g.length();
        uxb uxbVar = zxbVar.i;
        if (length > 0) {
            uxbVar.w(g);
        } else {
            uxbVar.j = true;
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        zxbVar.i.v(d);
                        return;
                    }
                    zxbVar.l(this);
                    zxbVar.c = p0c.a;
                    return;
                }
                int[] c = zxbVar.c('\"', true);
                uxb uxbVar2 = zxbVar.i;
                if (c != null) {
                    uxbVar2.x(c);
                    return;
                } else {
                    uxbVar2.v('&');
                    return;
                }
            }
            zxbVar.c = p0c.e0;
            return;
        }
        zxbVar.m(this);
        zxbVar.i.v((char) 65533);
    }
}
