package defpackage;
public enum g1c extends q2c {
    public g1c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        String g = kl1Var.g(q2c.F0);
        int length = g.length();
        uzb uzbVar = a0cVar.i;
        if (length > 0) {
            uzbVar.w(g);
        } else {
            uzbVar.j = true;
        }
        char d = kl1Var.d();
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
                uzb uzbVar2 = a0cVar.i;
                if (c != null) {
                    uzbVar2.x(c);
                    return;
                } else {
                    uzbVar2.v('&');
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
