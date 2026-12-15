package defpackage;
public enum t5c extends e7c {
    public t5c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        String g = ul1Var.g(e7c.G0);
        int length = g.length();
        i4c i4cVar = o4cVar.i;
        if (length > 0) {
            i4cVar.w(g);
        } else {
            i4cVar.j = true;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        o4cVar.i.v(d);
                        return;
                    }
                    o4cVar.l(this);
                    o4cVar.c = e7c.a;
                    return;
                }
                int[] c = o4cVar.c('\"', true);
                i4c i4cVar2 = o4cVar.i;
                if (c != null) {
                    i4cVar2.x(c);
                    return;
                } else {
                    i4cVar2.v('&');
                    return;
                }
            }
            o4cVar.c = e7c.e0;
            return;
        }
        o4cVar.m(this);
        o4cVar.i.v((char) 65533);
    }
}
