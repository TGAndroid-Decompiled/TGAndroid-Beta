package defpackage;
public enum u2c extends f4c {
    public u2c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        String g = jl1Var.g(f4c.G0);
        int length = g.length();
        k1c k1cVar = p1cVar.i;
        if (length > 0) {
            k1cVar.w(g);
        } else {
            k1cVar.j = true;
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        p1cVar.i.v(d);
                        return;
                    }
                    p1cVar.l(this);
                    p1cVar.c = f4c.a;
                    return;
                }
                int[] c = p1cVar.c('\"', true);
                k1c k1cVar2 = p1cVar.i;
                if (c != null) {
                    k1cVar2.x(c);
                    return;
                } else {
                    k1cVar2.v('&');
                    return;
                }
            }
            p1cVar.c = f4c.e0;
            return;
        }
        p1cVar.m(this);
        p1cVar.i.v((char) 65533);
    }
}
