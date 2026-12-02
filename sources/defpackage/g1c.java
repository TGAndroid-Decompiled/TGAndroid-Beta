package defpackage;
public enum g1c extends q2c {
    public g1c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        String g = jl1Var.g(q2c.F0);
        int length = g.length();
        vzb vzbVar = a0cVar.i;
        if (length > 0) {
            vzbVar.w(g);
        } else {
            vzbVar.j = true;
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        a0cVar.i.v(d);
                        return;
                    } else {
                        a0cVar.c = q2c.e0;
                        return;
                    }
                }
                int[] c = a0cVar.c('\'', true);
                vzb vzbVar2 = a0cVar.i;
                if (c != null) {
                    vzbVar2.x(c);
                    return;
                } else {
                    vzbVar2.v('&');
                    return;
                }
            }
            a0cVar.l(this);
            a0cVar.c = q2c.a;
            return;
        }
        a0cVar.m(this);
        a0cVar.i.v((char) 65533);
    }
}
