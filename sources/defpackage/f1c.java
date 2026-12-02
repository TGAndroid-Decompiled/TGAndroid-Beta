package defpackage;
public enum f1c extends q2c {
    public f1c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        String g = jl1Var.g(q2c.G0);
        int length = g.length();
        vzb vzbVar = a0cVar.i;
        if (length > 0) {
            vzbVar.w(g);
        } else {
            vzbVar.j = true;
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        a0cVar.i.v(d);
                        return;
                    }
                    a0cVar.l(this);
                    a0cVar.c = q2c.a;
                    return;
                }
                int[] c = a0cVar.c('\"', true);
                vzb vzbVar2 = a0cVar.i;
                if (c != null) {
                    vzbVar2.x(c);
                    return;
                } else {
                    vzbVar2.v('&');
                    return;
                }
            }
            a0cVar.c = q2c.e0;
            return;
        }
        a0cVar.m(this);
        a0cVar.i.v((char) 65533);
    }
}
