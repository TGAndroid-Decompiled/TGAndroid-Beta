package defpackage;
public enum p5c extends a7c {
    public p5c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        String g = ul1Var.g(a7c.G0);
        int length = g.length();
        e4c e4cVar = k4cVar.i;
        if (length > 0) {
            e4cVar.w(g);
        } else {
            e4cVar.j = true;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        k4cVar.i.v(d);
                        return;
                    }
                    k4cVar.l(this);
                    k4cVar.c = a7c.a;
                    return;
                }
                int[] c = k4cVar.c('\"', true);
                e4c e4cVar2 = k4cVar.i;
                if (c != null) {
                    e4cVar2.x(c);
                    return;
                } else {
                    e4cVar2.v('&');
                    return;
                }
            }
            k4cVar.c = a7c.e0;
            return;
        }
        k4cVar.m(this);
        k4cVar.i.v((char) 65533);
    }
}
