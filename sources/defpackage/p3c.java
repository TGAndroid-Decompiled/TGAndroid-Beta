package defpackage;
public enum p3c extends a5c {
    public p3c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        String g = rl1Var.g(a5c.G0);
        int length = g.length();
        f2c f2cVar = k2cVar.i;
        if (length > 0) {
            f2cVar.w(g);
        } else {
            f2cVar.j = true;
        }
        char d = rl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        k2cVar.i.v(d);
                        return;
                    }
                    k2cVar.l(this);
                    k2cVar.c = a5c.a;
                    return;
                }
                int[] c = k2cVar.c('\"', true);
                f2c f2cVar2 = k2cVar.i;
                if (c != null) {
                    f2cVar2.x(c);
                    return;
                } else {
                    f2cVar2.v('&');
                    return;
                }
            }
            k2cVar.c = a5c.e0;
            return;
        }
        k2cVar.m(this);
        k2cVar.i.v((char) 65533);
    }
}
